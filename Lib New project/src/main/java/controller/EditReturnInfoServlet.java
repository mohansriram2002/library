package controller;

import daointerface.AddRecordsDAOInterface;
import daoimplementation.AddRecordsDAOImpl;
import model.AddRecords;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/EditReturnInfoServlet")
public class EditReturnInfoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int recordId = Integer.parseInt(request.getParameter("recordId"));

            AddRecordsDAOInterface dao = new AddRecordsDAOImpl();
            AddRecords record = dao.getRecordById(recordId);

            if (record != null) {
                request.setAttribute("record", record);
                request.getRequestDispatcher("updateReturn.jsp").forward(request, response);
            } else {
                response.getWriter().println("Record not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
