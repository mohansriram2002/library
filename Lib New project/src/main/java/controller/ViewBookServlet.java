package controller;

import service.BookServiceInterface;
import service.ViewBookServiceInterface;
import serviceimplementation.BookServiceImpl;
import serviceimplementation.ViewBookServiceImpl;
import model.ViewBook;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/viewBooks")
public class ViewBookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final ViewBookServiceInterface viewBookService = new ViewBookServiceImpl();
    private final BookServiceInterface bookService = new BookServiceImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String genre = request.getParameter("genre");
        String language = request.getParameter("language");
        String author = request.getParameter("author");
        String title = request.getParameter("title");
        String isbn = request.getParameter("isbn");

        if (title != null && !title.trim().isEmpty()) {
            isbn = null;
        } else if (isbn != null && !isbn.trim().isEmpty()) {
            title = null;
        }

        List<ViewBook> books = viewBookService.getFilteredBooks(genre, language, author, title, isbn);
        List<String> authors = bookService.getAllAuthors();
        List<String> genres = bookService.getAllGenres();
        List<String> languages = bookService.getAllLanguages();

        request.setAttribute("bookList", books);
        request.setAttribute("authors", authors);
        request.setAttribute("genres", genres);
        request.setAttribute("languages", languages);

        request.getRequestDispatcher("viewBookList.jsp").forward(request, response);
    }
}
