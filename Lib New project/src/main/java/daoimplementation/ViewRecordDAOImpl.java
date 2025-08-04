package daoimplementation;

import daointerface.ViewRecordDAOInterface;
import model.AddRecords;
import com.library.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ViewRecordDAOImpl implements ViewRecordDAOInterface {

    @Override
    public List<AddRecords> selectAllRecords(
            String borrowDateFrom, String borrowDateTo,
            String dueDateFrom, String dueDateTo,
            String returnDateFrom, String returnDateTo) {

        List<AddRecords> records = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM Borrow_records WHERE 1=1");

        if (borrowDateFrom != null && !borrowDateFrom.isEmpty()) {
            sql.append(" AND borrow_date >= ?");
        }
        if (borrowDateTo != null && !borrowDateTo.isEmpty()) {
            sql.append(" AND borrow_date <= ?");
        }
        if (dueDateFrom != null && !dueDateFrom.isEmpty()) {
            sql.append(" AND due_date >= ?");
        }
        if (dueDateTo != null && !dueDateTo.isEmpty()) {
            sql.append(" AND due_date <= ?");
        }
        if (returnDateFrom != null && !returnDateFrom.isEmpty()) {
            sql.append(" AND return_date >= ?");
        }
        if (returnDateTo != null && !returnDateTo.isEmpty()) {
            sql.append(" AND return_date <= ?");
        }

        sql.append(" ORDER BY borrower_name ASC");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            int paramIndex = 1;

            if (borrowDateFrom != null && !borrowDateFrom.isEmpty()) {
                stmt.setDate(paramIndex++, Date.valueOf(borrowDateFrom));
            }
            if (borrowDateTo != null && !borrowDateTo.isEmpty()) {
                stmt.setDate(paramIndex++, Date.valueOf(borrowDateTo));
            }
            if (dueDateFrom != null && !dueDateFrom.isEmpty()) {
                stmt.setDate(paramIndex++, Date.valueOf(dueDateFrom));
            }
            if (dueDateTo != null && !dueDateTo.isEmpty()) {
                stmt.setDate(paramIndex++, Date.valueOf(dueDateTo));
            }
            if (returnDateFrom != null && !returnDateFrom.isEmpty()) {
                stmt.setDate(paramIndex++, Date.valueOf(returnDateFrom));
            }
            if (returnDateTo != null && !returnDateTo.isEmpty()) {
                stmt.setDate(paramIndex++, Date.valueOf(returnDateTo));
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                AddRecords record = new AddRecords();
                record.setRecordId(rs.getInt("record_id"));
                record.setIsbn(rs.getString("isbn"));
                record.setBorrowerName(rs.getString("borrower_name"));
                record.setBorrowerContact(rs.getString("borrower_contact"));
                record.setBorrowDate(rs.getDate("borrow_date"));
                record.setDueDate(rs.getDate("due_date"));
                record.setReturnDate(rs.getDate("return_date"));
                record.setFineAmount(rs.getDouble("fine_amount"));
                record.setStatus(rs.getString("status"));

                records.add(record);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return records;
    }
}
