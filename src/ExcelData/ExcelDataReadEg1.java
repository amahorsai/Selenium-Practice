package ExcelData;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelDataReadEg1 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream myFile = new FileInputStream("C:\\Users\\dell\\Desktop\\Ajay\\PIC\\testData.xlsx");
//		String data = WorkbookFactory.create(myFile).getSheet("IND").getRow(0).getCell(0).getStringCellValue();
//		System.out.println(data);
		
		FileInputStream myFile = new FileInputStream("C:\\Users\\dell\\Desktop\\Ajay\\PIC\\testData.xlsx");
		String mahorsData = WorkbookFactory.create(myFile).getSheet("Mahor").getRow(0).getCell(0).getStringCellValue();
		System.out.println(mahorsData);
		
		
		
		
		

	}

} 
