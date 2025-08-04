package controller;

import dao.ViewRecordDAO;
import model.AddRecords;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/ViewRecordServlet")
public class ViewRecordServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ViewRecordDAO viewRecordDAO;

    public void init() {
        viewRecordDAO = new ViewRecordDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String borrowDateFrom = request.getParameter("borrowDateFrom");
        String borrowDateTo = request.getParameter("borrowDateTo");
        String dueDateFrom = request.getParameter("dueDateFrom");
        String dueDateTo = request.getParameter("dueDateTo");
        String returnDateFrom = request.getParameter("returnDateFrom");
        String returnDateTo = request.getParameter("returnDateTo");

        List<AddRecords> records = viewRecordDAO.selectAllRecords(
            borrowDateFrom, borrowDateTo,
            dueDateFrom, dueDateTo,
            returnDateFrom, returnDateTo
        );

        request.setAttribute("recordList", records);
        RequestDispatcher dispatcher = request.getRequestDispatcher("viewrecord.jsp");
        dispatcher.forward(request, response);
    }
}
