package daointerface;

import model.AddRecords;
import java.util.List;

public interface AddRecordsDAOInterface {
    boolean insertRecord(AddRecords record);
    boolean deleteRecord(int recordId);
    AddRecords getRecordById(int recordId);
    boolean updateRecordBasic(AddRecords record);
    boolean updateReturnInfo(AddRecords record);
    List<AddRecords> getAllRecords();
}
