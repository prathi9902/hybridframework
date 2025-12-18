package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;

public class ExcelUtil2 {

	 static Workbook workbook ;
	 static Sheet sheet;

    public  ExcelUtil2(String sheetName ) {
    	try {
    		String excel_path = System.getProperty("user.dir") + "/src/main/resources/POM_Form_TestData.xlsx";

    		FileInputStream fis = new FileInputStream(excel_path);
            
            workbook = WorkbookFactory.create(fis);
            
            sheet = workbook.getSheet(sheetName);
            
        } catch (Exception e) { //file is missing
            e.printStackTrace();
        }
    }
    	
    	public int getRowCount() {
            return sheet.getPhysicalNumberOfRows();
        }

        public String getCellData(int row, int col) {
            return sheet.getRow(row).getCell(col).toString();
        }
}