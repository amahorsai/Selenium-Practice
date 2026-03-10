package ExcelData;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Eg3 {

//This example is to understand how to read whole row
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream myFile = new FileInputStream("C:\\Users\\dell\\Desktop\\Ajay\\PIC\\testData.xlsx");
		Sheet mySheet = WorkbookFactory.create(myFile).getSheet("Mahor");

		// Travesrsing for Rows
		for (int i = 0; i < 6; i++) {
			// for loop use is reading whole row
			// row will fix and cell will vary
			String myData = mySheet.getRow(0).getCell(i).getStringCellValue();
			System.out.print(myData + " ");
		}

	}

}
