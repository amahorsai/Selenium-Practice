package ExcelData;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eg8 {
    //How to read all exceldata and how to fill the the textfeild then we use in sendKeys,dropdown. 
	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://en-gb.facebook.com/r.php?entry_point=login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));

		WebElement firstnameFeild = driver.findElement(By.name("firstname"));
		WebElement lastnameFeild = driver.findElement(By.name("lastname"));

		FileInputStream myfile = new FileInputStream("C:\\Users\\dell\\Desktop\\Ajay\\PIC\\testData.xlsx");
		Sheet mySheet = WorkbookFactory.create(myfile).getSheet("FacebookData");
		String firstName = mySheet.getRow(0).getCell(0).getStringCellValue();
		String lastName = mySheet.getRow(0).getCell(1).getStringCellValue();

		firstnameFeild.sendKeys(firstName);
		lastnameFeild.sendKeys(lastName);

	}

}
