package serviceimplementation;

import daointerface.BookDAOInterface;
import daoimplementation.BookDAOImpl;
import model.Book;
import service.BookServiceInterface;

import java.util.List;

public class BookServiceImpl implements BookServiceInterface {

    private BookDAOInterface bookDAO;

    public BookServiceImpl() {
        this.bookDAO = new BookDAOImpl();  
    }

    @Override
    public boolean addBook(Book book) {
        return bookDAO.addBook(book);
    }

    @Override
    public boolean updateBook(Book book) {
        return bookDAO.updateBook(book);
    }

    @Override
    public Book getBookById(int bookId) {
        return bookDAO.getBookById(bookId);
    }

    @Override
    public List<String> getAllAuthors() {
        return bookDAO.getAllAuthors();
    }

    @Override
    public List<String> getAllGenres() {
        return bookDAO.getAllGenres();
    }

    @Override
    public List<String> getAllLanguages() {
        return bookDAO.getAllLanguages();
    }
}
