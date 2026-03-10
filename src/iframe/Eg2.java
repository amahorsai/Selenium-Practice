package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eg2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='frame_3.html']")));
		//driver.findElement(By.xpath("//frame[@src='frame_3.html']"));//copy this line in frame(); method 
		System.out.println("my frame is 3 nm");
		driver.findElement(By.name("mytext3")).sendKeys("ajay");
		driver.switchTo().frame(0);
      	driver.findElement(By.xpath("(//div[@class='AB7Lab Id5V1'])[1]")).click();
		driver.switchTo().defaultContent();
		driver.switchTo().frame(3);
		driver.findElement(By.name("mytext4")).sendKeys("xyz");
		
	}

}
