package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeTest {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.w3schools.com/Html/tryit.asp?filename=tryhtml_default");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		String text1 = driver.findElement(By.xpath("//span[text()='Page Title']")).getText();
		System.out.println(text1);
		//switch selenium focus main page to iframe page by using driver switchTo.frame();method. 
		driver.switchTo().frame("iframeResult");
		String text2 = driver.findElement(By.xpath("//h1[text()='This is a Heading']")).getText();
		System.out.println(text2);
		driver.switchTo().defaultContent();//main page
		
		
	}

}
