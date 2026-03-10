package ExcelData;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Eg5 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		FileInputStream myfile = new FileInputStream("C:\\Users\\dell\\Desktop\\Ajay\\PIC\\testData.xlsx");
		Sheet mySheet = WorkbookFactory.create(myfile).getSheet("Mahor");
		int lastRowNum = mySheet.getLastRowNum();
		int lastCellNum = mySheet.getRow(lastRowNum).getLastCellNum() - 1;

		// Outer for loop ----> for Row
		for (int i = 0; i <= lastRowNum; i++)
			// inner for loop --->for column/cells
			for (int j = 0; j <= lastCellNum; j++) {
				String myData = mySheet.getRow(i).getCell(j).getStringCellValue();
				System.out.println(myData + " ");
			}
		System.out.println();

	}

}
