package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import service.ViewBookServiceInterface;
import serviceimplementation.ViewBookServiceImpl;

@WebServlet("/deleteBook")
public class DeleteBookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

   
    private final ViewBookServiceInterface viewBookService = new ViewBookServiceImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int bookId = Integer.parseInt(request.getParameter("id"));
            viewBookService.deleteBook(bookId); 
        } catch (NumberFormatException e) {
            e.printStackTrace(); 
        }

        response.sendRedirect("viewBooks"); 
    }
}
