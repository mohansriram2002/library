package controller;

import daointerface.AddRecordsDAOInterface;
import daoimplementation.AddRecordsDAOImpl;
import model.AddRecords;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/AddRecordServlet")
public class AddRecordServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String isbn = request.getParameter("isbn");
            String borrowerName = request.getParameter("borrower_name");
            String borrowerContact = request.getParameter("borrower_contact");
            String borrowDateStr = request.getParameter("borrow_date");

            if (isbn == null || isbn.trim().isEmpty()) {
                throw new Exception("ISBN is required.");
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date borrowDate = sdf.parse(borrowDateStr);

            AddRecords record = new AddRecords(isbn, borrowerName, borrowerContact, borrowDate);
            
            // ✅ Use the interface and implementation
            AddRecordsDAOInterface dao = new AddRecordsDAOImpl();

            boolean success = dao.insertRecord(record);
            if (success) {
                response.sendRedirect("recordSuccess.jsp");
            } else {
                request.setAttribute("error", "Failed to add borrow record.");
                request.getRequestDispatcher("addRecords.jsp").forward(request, response);
            }

        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("addRecords.jsp").forward(request, response);
        }
    }
}
