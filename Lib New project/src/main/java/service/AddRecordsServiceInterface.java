package service;

import model.AddRecords;
import java.util.List;

public interface AddRecordsServiceInterface {
    boolean insertRecord(AddRecords record);
    boolean deleteRecord(int recordId);
    AddRecords getRecordById(int recordId);
    boolean updateRecordBasic(AddRecords record);
    boolean updateReturnInfo(AddRecords record);
    List<AddRecords> getAllRecords();
}