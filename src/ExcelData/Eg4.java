package ExcelData;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Eg4 {

	//This example is to understand how to read whole cell
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream myFile = new FileInputStream("C:\\Users\\dell\\Desktop\\Ajay\\PIC\\testData.xlsx");
		Sheet mySheet = WorkbookFactory.create(myFile).getSheet("Mahor");
		for (int i = 0; i <= 5; i++) {

			//while reading whole column
			//column will fix and row will vary
			String myData = mySheet.getRow(i).getCell(0).getStringCellValue();
			System.out.println(myData);
		}

	}

}
