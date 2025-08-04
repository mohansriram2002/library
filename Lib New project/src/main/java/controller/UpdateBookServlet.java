package controller;

import model.Book;
import service.BookServiceInterface;
import serviceimplementation.BookServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/UpdateBookServlet")
public class UpdateBookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int bookId = Integer.parseInt(request.getParameter("book_id"));
            String title = request.getParameter("title");
            String author = request.getParameter("author");
            String publisher = request.getParameter("publisher");
            String isbn = request.getParameter("isbn");
            String genre = request.getParameter("genre");
            String language = request.getParameter("language");
            int publicationYear = Integer.parseInt(request.getParameter("publication_year"));
            int quantityTotal = Integer.parseInt(request.getParameter("quantity_total"));
            String shelfLocation = request.getParameter("shelf_location");

            
            int quantityAvailable = quantityTotal; 

            Book book = new Book(title, author, publisher, isbn, genre, language,
                                 publicationYear, quantityTotal, quantityAvailable, shelfLocation);
            book.setBookId(bookId);

            BookServiceInterface service = new BookServiceImpl();
            boolean updated = service.updateBook(book);

            if (updated) {
                response.sendRedirect("viewBooks"); 
            } else {
                request.setAttribute("errorMessage", "Book update failed.");
                request.getRequestDispatcher("error.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "An error occurred while updating the book: " + e.getMessage());
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}
