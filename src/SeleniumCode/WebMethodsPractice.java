package SeleniumCode;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebMethodsPractice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://vctcpune.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);

		String Title = driver.getTitle();
		System.out.println("web page title is" + Title);

		String url = driver.getCurrentUrl();
		System.out.println("web page url is " + url);

		driver.navigate().to("https://www.google.com/");
		Thread.sleep(1000);

		driver.navigate().back();
		Thread.sleep(1000);
		driver.navigate().forward();
		Thread.sleep(1000);
		driver.navigate().refresh();
		//driver.close();
		driver.quit();
		
	
		
	}

}
