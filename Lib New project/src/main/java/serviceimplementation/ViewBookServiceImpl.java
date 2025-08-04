package serviceimplementation;

import daointerface.ViewBookDAOInterface;
import daoimplementation.ViewBookDAOImpl;
import model.ViewBook;
import service.ViewBookServiceInterface;

import java.util.List;

public class ViewBookServiceImpl implements ViewBookServiceInterface {

    private ViewBookDAOInterface viewBookDAO = new ViewBookDAOImpl();

    @Override
    public List<ViewBook> getFilteredBooks(String genre, String language, String author, String titleSearch, String isbnSearch) {
        return viewBookDAO.getFilteredBooks(genre, language, author, titleSearch, isbnSearch);
    }

    @Override
    public void deleteBook(int bookId) {
        viewBookDAO.deleteBook(bookId);
    }
}
