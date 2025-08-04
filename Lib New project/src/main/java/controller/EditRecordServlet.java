package controller;

import daointerface.AddRecordsDAOInterface;
import daoimplementation.AddRecordsDAOImpl;
import model.AddRecords;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/EditRecordServlet")
public class EditRecordServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        try {
            int recordId = Integer.parseInt(request.getParameter("recordId"));

            // ✅ Use interface and implementation
            AddRecordsDAOInterface dao = new AddRecordsDAOImpl();
            AddRecords record = dao.getRecordById(recordId);

            if (record != null) {
                request.setAttribute("record", record);
                request.setAttribute("editMode", true); 
                request.getRequestDispatcher("addRecords.jsp").forward(request, response);
            } else {
                response.getWriter().println("Record not found.");
            }
        } catch (NumberFormatException e) {
            response.getWriter().println("Invalid record ID.");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error retrieving record: " + e.getMessage());
        }
    }
}
