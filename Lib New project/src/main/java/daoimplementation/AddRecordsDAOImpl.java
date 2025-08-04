package daoimplementation;

import daointerface.AddRecordsDAOInterface;
import model.AddRecords;
import com.library.util.DBConnection;
import dao.BookLookupDAO;

import java.sql.*;
import java.util.*;

public class AddRecordsDAOImpl implements AddRecordsDAOInterface {

    @Override
    public boolean insertRecord(AddRecords record) {
        String sql = "INSERT INTO Borrow_records (book_id, isbn, borrower_name, borrower_contact, borrow_date, due_date, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            BookLookupDAO bookDAO = new BookLookupDAO();
            int bookId = bookDAO.getBookIdByISBN(record.getIsbn());

            if (bookId == -1) {
                throw new RuntimeException("Book not found for ISBN: " + record.getIsbn());
            }

            stmt.setInt(1, bookId);
            stmt.setString(2, record.getIsbn());
            stmt.setString(3, record.getBorrowerName());
            stmt.setString(4, record.getBorrowerContact());

            java.util.Date borrowUtilDate = record.getBorrowDate();
            if (borrowUtilDate == null) {
                throw new IllegalArgumentException("Borrow date cannot be null.");
            }
            java.sql.Date borrowDate = new java.sql.Date(borrowUtilDate.getTime());
            stmt.setDate(5, borrowDate);

            Calendar cal = Calendar.getInstance();
            cal.setTime(borrowUtilDate);
            cal.add(Calendar.DATE, 10);
            java.util.Date dueUtilDate = cal.getTime();
            java.sql.Date dueDate = new java.sql.Date(dueUtilDate.getTime());

            stmt.setDate(6, dueDate);
            stmt.setString(7, "Borrowed");

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("SQL Error: " + e.getMessage());
        }
    }

    @Override
    public boolean deleteRecord(int recordId) {
        String sql = "DELETE FROM Borrow_records WHERE record_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, recordId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error deleting record: " + e.getMessage());
        }
    }

    @Override
    public AddRecords getRecordById(int recordId) {
        AddRecords record = null;
        String sql = "SELECT br.*, b.title FROM Borrow_records br JOIN Books b ON br.book_id = b.book_id WHERE br.record_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, recordId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                record = new AddRecords();
                record.setRecordId(rs.getInt("record_id"));
                record.setIsbn(rs.getString("isbn"));
                record.setBorrowerName(rs.getString("borrower_name"));
                record.setBorrowerContact(rs.getString("borrower_contact"));
                record.setBorrowDate(rs.getDate("borrow_date"));
                record.setDueDate(rs.getDate("due_date"));
                record.setReturnDate(rs.getDate("return_date"));
                record.setStatus(rs.getString("status"));
                record.setFineAmount(rs.getDouble("fine_amount"));
                record.setBookTitle(rs.getString("title"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return record;
    }

    @Override
    public boolean updateRecordBasic(AddRecords record) {
        String sql = "UPDATE Borrow_records SET isbn = ?, borrower_name = ?, borrower_contact = ?, borrow_date = ? WHERE record_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, record.getIsbn());
            stmt.setString(2, record.getBorrowerName());
            stmt.setString(3, record.getBorrowerContact());

            java.util.Date utilDate = record.getBorrowDate();
            stmt.setDate(4, utilDate != null ? new java.sql.Date(utilDate.getTime()) : null);

            stmt.setInt(5, record.getRecordId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateReturnInfo(AddRecords record) {
        String sql = "UPDATE Borrow_records SET return_date = ?, status = ?, fine_amount = ? WHERE record_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (record.getReturnDate() != null) {
                stmt.setDate(1, new java.sql.Date(record.getReturnDate().getTime()));
            } else {
                stmt.setNull(1, java.sql.Types.DATE);
            }

            stmt.setString(2, record.getStatus());
            stmt.setDouble(3, record.getFineAmount());
            stmt.setInt(4, record.getRecordId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error updating return info: " + e.getMessage());
        }
    }

    @Override
    public List<AddRecords> getAllRecords() {
        List<AddRecords> list = new ArrayList<>();
        String sql = "SELECT br.*, b.title FROM Borrow_records br JOIN Books b ON br.book_id = b.book_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                AddRecords record = new AddRecords();
                record.setRecordId(rs.getInt("record_id"));
                record.setIsbn(rs.getString("isbn"));
                record.setBorrowerName(rs.getString("borrower_name"));
                record.setBorrowerContact(rs.getString("borrower_contact"));
                record.setBorrowDate(rs.getDate("borrow_date"));
                record.setDueDate(rs.getDate("due_date"));
                record.setReturnDate(rs.getDate("return_date"));
                record.setStatus(rs.getString("status"));
                record.setFineAmount(rs.getDouble("fine_amount"));
                record.setBookTitle(rs.getString("title"));
                list.add(record);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
