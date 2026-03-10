package SeleniumCode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorpractice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#email")).sendKeys("ajay");// cssSelector with tagname and id
		driver.findElement(By.cssSelector("input[name=pass]")).sendKeys("9561516105");// cssSelector with tagname attributename
	                                                                               	// and attribute value
		Thread.sleep(1000);														
		driver.findElement(By.cssSelector("a._8esh")).click();//cssSelector with tagname and class
	}

}
