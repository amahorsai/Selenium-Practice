package chromeOptionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Incognito {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://vctcpune.com/");
		Thread.sleep(2000);
		String text = driver.findElement(By.xpath("//p[text()='Our AIM, 1 Job = 1 FAMILY = 5 PERSON']")).getText();
		System.out.println(text);
	}

}
