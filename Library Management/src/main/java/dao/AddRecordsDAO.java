package dao;

import model.AddRecords;
import com.library.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class AddRecordsDAO {

   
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

            Date borrowDate = record.getBorrowDate();
            if (borrowDate == null) {
                throw new IllegalArgumentException("Borrow date cannot be null.");
            }

            stmt.setDate(5, new java.sql.Date(borrowDate.getTime()));

            Calendar cal = Calendar.getInstance();
            cal.setTime(borrowDate);
            cal.add(Calendar.DATE, 10);
            Date dueDate = cal.getTime();

            stmt.setDate(6, new java.sql.Date(dueDate.getTime()));
            stmt.setString(7, "Borrowed");

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("SQL Error: " + e.getMessage());
        }
    }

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

    public boolean updateRecordBasic(AddRecords record) {
        String sql = "UPDATE Borrow_records SET isbn = ?, borrower_name = ?, borrower_contact = ?, borrow_date = ? WHERE record_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, record.getIsbn());
            stmt.setString(2, record.getBorrowerName());
            stmt.setString(3, record.getBorrowerContact());
            stmt.setDate(4, new java.sql.Date(record.getBorrowDate().getTime()));
            stmt.setInt(5, record.getRecordId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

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
