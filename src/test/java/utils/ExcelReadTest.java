package utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;

public class ExcelReadTest {

    public static void main(String[] args) {

        try {
            FileInputStream fis =
                new FileInputStream("src/test/resources/loginData.xlsx");

            Workbook wb = WorkbookFactory.create(fis);
            Sheet sheet = wb.getSheetAt(0);

            int rows = sheet.getLastRowNum();

            for (int i = 1; i <= rows; i++) {
                String username =
                        sheet.getRow(i).getCell(0).getStringCellValue();
                String password =
                        sheet.getRow(i).getCell(1).getStringCellValue();

                System.out.println(username + " | " + password);
            }

            wb.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
