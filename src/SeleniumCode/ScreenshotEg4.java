package SeleniumCode;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotEg4 {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);

		String timestamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest = new File(
				"C:\\Users\\dell\\eclipse-workspace\\SeleniumPractice\\Screenshot\\testfile "+timestamp+".jpeg");
		FileHandler.copy(src, dest);
	}

}
