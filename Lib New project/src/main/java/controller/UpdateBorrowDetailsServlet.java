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

@WebServlet("/UpdateBorrowDetailsServlet")
public class UpdateBorrowDetailsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int recordId = Integer.parseInt(request.getParameter("recordId"));
            String isbn = request.getParameter("isbn");
            String name = request.getParameter("borrower_name");
            String contact = request.getParameter("borrower_contact");
            String borrowDateStr = request.getParameter("borrow_date");

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date borrowDate = sdf.parse(borrowDateStr);

            AddRecords record = new AddRecords();
            record.setRecordId(recordId);
            record.setIsbn(isbn);
            record.setBorrowerName(name);
            record.setBorrowerContact(contact);
            record.setBorrowDate(borrowDate);

            AddRecordsDAOInterface dao = new AddRecordsDAOImpl();
            if (dao.updateRecordBasic(record)) {
                response.sendRedirect("ViewRecordServlet");
            } else {
                request.setAttribute("error", "Failed to update record.");
                request.getRequestDispatcher("addRecords.jsp").forward(request, response);
            }

        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("addRecords.jsp").forward(request, response);
        }
    }
}
