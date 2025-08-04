package controller;

import dao.AddRecordsDAO;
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
        int recordId = Integer.parseInt(request.getParameter("recordId"));
        AddRecordsDAO dao = new AddRecordsDAO();
        AddRecords record = dao.getRecordById(recordId);

        if (record != null) {
            request.setAttribute("record", record);
            request.setAttribute("editMode", true); 
            request.getRequestDispatcher("addRecords.jsp").forward(request, response);
        } else {
            response.getWriter().println("Record not found.");
        }
    }
}
