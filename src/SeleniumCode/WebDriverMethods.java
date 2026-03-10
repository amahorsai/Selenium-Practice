package SeleniumCode;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?locale=en_GB&display=page");
		Thread.sleep(2000);
		driver.manage().window().maximize();

		driver.navigate().to("https://vctcpune.com/");
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.navigate().refresh();
	  //driver.close();
     
		String Title = driver.getTitle();
		System.out.println("title of webpage is "+ Title);
		
		String URL = driver.getCurrentUrl();
		System.out.println("webpage url is "+URL);
		//driver.close();
		driver.quit();
	}

}
