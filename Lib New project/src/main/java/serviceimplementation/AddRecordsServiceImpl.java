
package serviceimplementation;

import daointerface.AddRecordsDAOInterface;
import daoimplementation.AddRecordsDAOImpl;

import model.AddRecords;
import service.AddRecordsServiceInterface;

import java.util.List;

public class AddRecordsServiceImpl implements AddRecordsServiceInterface {

    private final AddRecordsDAOInterface dao;

    public AddRecordsServiceImpl() {
        this.dao = new AddRecordsDAOImpl();
    }

    @Override
    public boolean insertRecord(AddRecords record) {
        return dao.insertRecord(record);
    }

    @Override
    public boolean deleteRecord(int recordId) {
        return dao.deleteRecord(recordId);
    }

    @Override
    public AddRecords getRecordById(int recordId) {
        return dao.getRecordById(recordId);
    }

    @Override
    public boolean updateRecordBasic(AddRecords record) {
        return dao.updateRecordBasic(record);
    }

    @Override
    public boolean updateReturnInfo(AddRecords record) {
        return dao.updateReturnInfo(record);
    }

    @Override
    public List<AddRecords> getAllRecords() {
        return dao.getAllRecords();
    }
}
