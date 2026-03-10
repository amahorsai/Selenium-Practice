package chromeOptionsClass;

import java.util.ArrayList;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class MultipleChromeOptions {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		
		// options.addArguments("--incognito");
		// options.addArguments("--start-maximized");
		// options.addArguments("--disable-notifications");
		// options.addArguments("--disable-notifications");
		// options.addArguments("--headless=new");

		ArrayList<String> al = new ArrayList<String>();
		al.add("--incognito");
		al.add("--start-maximized");
		al.add("--disable-notifications");
		options.addArguments(al);
		WebDriver driver = new ChromeDriver (options);
		driver.get("https://www.justdial.com/");
		

		
//		String text = driver.findElement(By.xpath("//h2[text()='Trending Searches Near You']")).getText();
//		System.out.println("just dial text is "+ text);

	}

}
