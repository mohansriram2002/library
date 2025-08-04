package serviceimplementation;

import daointerface.ViewRecordDAOInterface;
import daoimplementation.ViewRecordDAOImpl;
import model.AddRecords;
import service.ViewRecordServiceInterface;

import java.util.List;

public class ViewRecordServiceImpl implements ViewRecordServiceInterface {

    private ViewRecordDAOInterface viewRecordDAO = new ViewRecordDAOImpl();

    @Override
    public List<AddRecords> getAllFilteredRecords(
            String borrowDateFrom, String borrowDateTo,
            String dueDateFrom, String dueDateTo,
            String returnDateFrom, String returnDateTo) {

        return viewRecordDAO.selectAllRecords(borrowDateFrom, borrowDateTo, dueDateFrom, dueDateTo, returnDateFrom, returnDateTo);
    }
}
