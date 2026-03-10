package ExcelData;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Eg2 {
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//This example is to understand return type of each feild
		//learn method getCellType,getNumericCellValue,getBooleanCellValue,getStringCellValue.
		FileInputStream myFile = new FileInputStream("C:\\Users\\dell\\Desktop\\Ajay\\PIC\\testData.xlsx");
		Workbook myWorkbook = WorkbookFactory.create(myFile);
		Sheet mySheet = myWorkbook.getSheet("Mahor");
		Row myRow = mySheet.getRow(0);
		Cell myCell = myRow.getCell(0);
		CellType myCellType = myCell.getCellType();
		System.out.println(myCellType);
		String myData = myCell.getStringCellValue();
		System.out.println(myData);
	}

}
