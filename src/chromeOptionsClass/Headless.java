package chromeOptionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class Headless {
	public static void main(String[] args) {
		FirefoxOptions options = new FirefoxOptions();
		options.addArguments("--headless");
		WebDriver driver = new FirefoxDriver(options);
		driver.manage().window().maximize();
		driver.get("https://vctcpune.com/");
		String text = driver.findElement(By.xpath("//p[text()='Our AIM, 1 Job = 1 FAMILY = 5 PERSON']")).getText();
		System.out.println(text);

	}

}
