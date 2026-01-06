package utility;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import java.io.IOException;

public class ExcelUtility {

    public static Object[][] getExcelData(String filePath, String sheetName) throws IOException {
        FileInputStream file = new FileInputStream(filePath);
        Workbook wb = WorkbookFactory.create(file);
        Sheet sheet = wb.getSheet(sheetName);

        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rows-1][cols]; // skip header row

        for (int i = 1; i < rows; i++) {
            Row row = sheet.getRow(i);
            for (int j = 0; j < cols; j++) {
                Cell cell = row.getCell(j);
                data[i-1][j] = cell.toString();
            }
        }

        wb.close();
        file.close();
        return data;
    }
}
