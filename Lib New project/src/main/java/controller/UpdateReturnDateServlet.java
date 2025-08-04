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

@WebServlet("/UpdateReturnDateServlet")
public class UpdateReturnDateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        try {
            int recordId = Integer.parseInt(request.getParameter("recordId"));
            String returnDateStr = request.getParameter("returnDate");
            String dueDateStr = request.getParameter("dueDate");

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date returnDate = sdf.parse(returnDateStr);
            Date dueDate = sdf.parse(dueDateStr);

            String status = "Returned";
            double fine = 0;

            if (returnDate.after(dueDate)) {
                long daysLate = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
                fine = daysLate * 10; // ₹10 per late day
            }

            AddRecords record = new AddRecords();
            record.setRecordId(recordId);
            record.setReturnDate(returnDate);
            record.setStatus(status);
            record.setFineAmount(fine);

            AddRecordsDAOInterface dao = new AddRecordsDAOImpl();
            boolean updated = dao.updateReturnInfo(record);

            if (updated) {
                response.sendRedirect("ViewRecordServlet");
            } else {
                request.setAttribute("error", "Update failed");
                request.getRequestDispatcher("updateReturn.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("updateReturn.jsp").forward(request, response);
        }
    }
}
