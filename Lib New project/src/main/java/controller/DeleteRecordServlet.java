package controller;

import daointerface.AddRecordsDAOInterface;
import daoimplementation.AddRecordsDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/DeleteRecordServlet")
public class DeleteRecordServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        try {
            String recordIdStr = request.getParameter("recordId");
            if (recordIdStr == null || recordIdStr.isEmpty()) {
                throw new IllegalArgumentException("Record ID is missing");
            }

            int recordId = Integer.parseInt(recordIdStr);

            // ✅ Correct usage
            AddRecordsDAOInterface dao = new AddRecordsDAOImpl();
            boolean deleted = dao.deleteRecord(recordId);

            if (deleted) {
                response.sendRedirect("ViewRecordServlet"); // or your desired page
            } else {
                response.getWriter().println("Record not found or already deleted.");
            }

        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.getWriter().println("Invalid record ID.");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error deleting record: " + e.getMessage());
        }
    }
}
