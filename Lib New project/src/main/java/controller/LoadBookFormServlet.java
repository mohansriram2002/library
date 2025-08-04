package controller;

import serviceimplementation.BookServiceImpl;
import service.BookServiceInterface;
import model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/LoadBookFormServlet")
public class LoadBookFormServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        BookServiceInterface service = new BookServiceImpl(); // Use service instead of DAO

        List<String> authors = service.getAllAuthors();
        List<String> genres = service.getAllGenres();
        List<String> languages = service.getAllLanguages();

        request.setAttribute("authors", authors);
        request.setAttribute("genres", genres);
        request.setAttribute("languages", languages);

        String idStr = request.getParameter("id");
        String edit = request.getParameter("edit");

        if (idStr != null && edit != null && edit.equals("true")) {
            int bookId = Integer.parseInt(idStr);
            Book book = service.getBookById(bookId);
            request.setAttribute("book", book);
            request.setAttribute("editMode", true);
        }

        request.getRequestDispatcher("addBook.jsp").forward(request, response);
    }
}
