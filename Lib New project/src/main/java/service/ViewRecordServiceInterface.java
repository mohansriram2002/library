package service;

import model.AddRecords;
import java.util.List;

public interface ViewRecordServiceInterface {
    List<AddRecords> getAllFilteredRecords(
        String borrowDateFrom, String borrowDateTo,
        String dueDateFrom, String dueDateTo,
        String returnDateFrom, String returnDateTo
    );
}
