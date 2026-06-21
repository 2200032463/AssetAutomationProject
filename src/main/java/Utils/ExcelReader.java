package Utils;


import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.io.FileInputStream;

public class ExcelReader {
    public static Object[][] getSheetData(String filePath, String sheetName) {
        Object[][] dataContainer = null;
        try {
            FileInputStream fis = new FileInputStream(new File(filePath));
            Workbook workbook = WorkbookFactory.create(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            int totalRows = sheet.getLastRowNum();
            int totalCols = sheet.getRow(0).getLastCellNum();

            dataContainer = new Object[totalRows][totalCols];

            for (int i = 1; i <= totalRows; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < totalCols; j++) {
                    Cell cell = row.getCell(j);
                    dataContainer[i - 1][j] = (cell == null) ? "" : cell.toString();
                }
            }
            workbook.close();
        } catch (Exception e) {
            System.err.println("Failed to read POI targets cleanly: " + e.getMessage());
        }
        return dataContainer;
    }
}