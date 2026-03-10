package utilitiesMethods;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonMethods {
	
	//Screenshot
	//ScrollIntoView
	//wait
	//ExcelReading
	//Dropdown
	
//	public static void getScreenshot(WebDriver driver,String screeShotName ) throws IOException {
//		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		String timestamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
//		String path = System.getProperty("user.dir");
//		File dest = new File(path+"\\Screenshot\\"+screeShotName+"_"+timestamp+".png");
//		System.out.println("Taking screenshot and saving at location"+dest);
//		FileHandler.copy(src,dest);
//
//	}
	
	public static void getScreenshot(WebDriver driver , String ScreenShotName) throws IOException {
		String timestamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		//String path = System.getProperty("user.dir");
		File dest = new File(".\\Screenshot\\"+ScreenShotName+"_"+timestamp+".png");
		FileHandler.copy(src, dest);
		System.out.println("Taking screenshot and saving at location"+dest);
		}
	
	public static void scrollIntoView(WebDriver driver,WebElement webElement) {
		JavascriptExecutor js =(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)",webElement);
		System.out.println("Scrolling Into View...."+webElement.getText());
	}
	
	public static void waitForElementExplicitly(WebDriver driver,WebElement webElement,long waitTime) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(3000));
		wait.until(ExpectedConditions.visibilityOf(webElement));
		System.out.println("waiting for element for"+ waitTime);
		
	}
	
	public static String readDataFromExcel(String sheetName,int row,int cell) throws EncryptedDocumentException, IOException {
		FileInputStream myfile = new FileInputStream("C:\\Users\\dell\\Desktop\\Ajay\\PIC\\testData.xlsx");
		Sheet mySheet = WorkbookFactory.create(myfile).getSheet(sheetName);
		String myData = mySheet.getRow(row).getCell(cell).getStringCellValue();
		System.out.println("reading data from Excel  "+ myData);
		return myData;
	}
	
	public static String readDataFromPropertiesFile(String key) throws IOException {
		Properties properties = new Properties();
		FileInputStream myfile = new FileInputStream("C:\\Users\\dell\\eclipse-workspace\\SeleniumPractice\\testProject.properties");
		properties.load(myfile);
		String value = properties.getProperty(key);
		System.out.println("reading " + key + " and value is " + value);
		return value;
	}
	
	public static void handleDropDownUsingVisibleText(WebElement element,String visibleText) {
		Select select = new Select(element);
		select.selectByVisibleText(visibleText);
		System.out.println("handling drop down,value is "+visibleText);
	}
											
}
