package daointerface;

import model.AddRecords;
import java.util.List;

public interface ViewRecordDAOInterface {
    List<AddRecords> selectAllRecords(
        String borrowDateFrom, String borrowDateTo,
        String dueDateFrom, String dueDateTo,
        String returnDateFrom, String returnDateTo
    );
}
