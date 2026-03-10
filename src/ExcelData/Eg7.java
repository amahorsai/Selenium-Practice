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

public class Eg7 {

	// This Example is Print all excelSheet data in console/Read all ExcelSheet.
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream myfile = new FileInputStream("C:\\Users\\dell\\Desktop\\Ajay\\PIC\\testData.xlsx");
		Workbook myWorkbook = WorkbookFactory.create(myfile);
		Sheet mySheet = myWorkbook.getSheet("SelfInfo");

		for (Row row : mySheet) {
			for (Cell cell : row) {
				CellType myCellType = cell.getCellType();
				// System.out.print(myCellType+" ");
				if (myCellType.equals(CellType.BLANK)) {
					System.out.print(" " + "\t");
				} else if (myCellType.equals(CellType.STRING)) {
					System.out.print(cell.getStringCellValue() + "\t ");
				} else if (myCellType.equals(CellType.NUMERIC)) {
					System.out.print(cell.getNumericCellValue() + " \t");
				} else if (myCellType.equals(CellType.BOOLEAN)) {
					System.out.print(cell.getBooleanCellValue() + "\t");
				}

			}
			System.out.println();
		}
	}

}
