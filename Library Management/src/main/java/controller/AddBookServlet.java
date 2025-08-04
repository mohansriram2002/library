package controller;

import model.Book;
import dao.BookDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/AddBookServlet")
public class AddBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;	
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String title = request.getParameter("title");
            String author = request.getParameter("author");
            String publisher = request.getParameter("publisher");
            String isbn = request.getParameter("isbn");
            String genre = request.getParameter("genre");
            String language = request.getParameter("language");
            int publicationYear = Integer.parseInt(request.getParameter("publication_year"));
            int quantityTotal = Integer.parseInt(request.getParameter("quantity_total"));
            String shelfLocation = request.getParameter("shelf_location");

            Book book = new Book(title, author, publisher, isbn, genre, language, publicationYear,
                    quantityTotal, quantityTotal, shelfLocation); // quantityAvailable = quantityTotal

            BookDAO dao = new BookDAO();
            if (dao.addBook(book)) {
                response.sendRedirect("success.jsp");
            } else {
                request.setAttribute("errorMessage", "Book insertion failed.");
                request.getRequestDispatcher("error.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error: " + e.getMessage());
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}
