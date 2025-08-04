package controller;

import dao.BookDAO;
import dao.ViewBookDAO;
import model.ViewBook;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/viewBooks")
public class ViewBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;	

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String bookIdParam = request.getParameter("bookId");
        String genre = request.getParameter("genre");
        String language = request.getParameter("language");
        String author = request.getParameter("author");
        String title = request.getParameter("title");
        String isbn = request.getParameter("isbn");

        ViewBookDAO viewBookDAO = new ViewBookDAO();
        BookDAO bookDAO = new BookDAO();

      
        if (bookIdParam != null && !bookIdParam.isEmpty()) {
            try {
                int bookId = Integer.parseInt(bookIdParam);
                ViewBook book = viewBookDAO.getBookById(bookId);
                if (book != null) {
                    genre = book.getGenre();
                    language = book.getLanguage();
                    author = book.getAuthor();
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

       
        if (title != null && !title.trim().isEmpty()) {
            isbn = null;
        } else if (isbn != null && !isbn.trim().isEmpty()) {
            title = null;
        }

        List<ViewBook> books = viewBookDAO.getFilteredBooks(genre, language, author, title, isbn);

       
        List<String> authors = bookDAO.getAllAuthors();
        List<String> genres = bookDAO.getAllGenres();
        List<String> languages = bookDAO.getAllLanguages();

      
        request.setAttribute("bookList", books);
        request.setAttribute("authors", authors);
        request.setAttribute("genres", genres);
        request.setAttribute("languages", languages);
        request.setAttribute("selectedGenre", genre);
        request.setAttribute("selectedLanguage", language);
        request.setAttribute("selectedAuthor", author);

        request.getRequestDispatcher("viewBookList.jsp").forward(request, response);
    }
}
