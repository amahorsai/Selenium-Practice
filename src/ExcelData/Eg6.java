package ExcelData;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Eg6 {

	// Read all sheet data in String

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream myfile = new FileInputStream("C:\\Users\\dell\\Desktop\\Ajay\\PIC\\testData.xlsx");
		Workbook myworkbook = WorkbookFactory.create(myfile);
		Sheet mySheet = myworkbook.getSheet("Mahor");
		for (Row row : mySheet) {
			for (Cell cell : row) {

				String myData = cell.getStringCellValue();

				System.out.print(myData + " ");

			}
			System.out.println();
		}

	}

}
