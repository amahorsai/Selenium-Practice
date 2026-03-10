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

public class ScreenshotEg6 {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://vctcpune.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		String timestamp = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-z").format(new Date());
		//String path = System.getProperty("user.dir");
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest= new File("C:\\Users\\dell\\eclipse-workspace\\JavaPractice\\Screenshot\\Screenshot3 "+timestamp+".jpeg");
		FileHandler.copy(src, dest);
	//	System.out.println(path);
		
	}

}
