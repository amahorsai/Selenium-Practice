package SeleniumCode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsXpath {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
//		driver.get("https://www.facebook.com/");
//		driver.manage().window().maximize();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("9561516105");//xpath by attribute name=attribute value
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Ajay@5896");
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//button[@name='login']")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//a[@role=\"button\"])[2]")).click();
//		
//		driver.navigate().to("https://vctcpune.com/");
//		//xpath by text:-
//		WebElement text = driver.findElement(By.xpath("//strong[text()='Velocity Corporate Training Center, Pune']"));
//		System.out.println(text.getText());
//		Thread.sleep(1000);
//		
//		WebElement Text = driver.findElement(By.xpath("//p[text()='Our AIM, 1 Job = 1 FAMILY = 5 PERSON']"));
//		System.out.println(Text.getText());
//		Thread.sleep(2000);
//		
		// xpath by containts
		// 1)contains with text

		driver.get("https://vctcpune.com/");
		driver.manage().window().maximize();
		WebElement containstext = driver.findElement(By.xpath("//strong[contains(text(),'Velocity Corporate')]"));
		System.out.println(containstext.getText());

		Thread.sleep(3000);

		// 2)contains with attribute
		
//		 WebElement Text = driver.findElement(By.xpath("(//a[contains(@class,'active')])[2]"));//xpath contains with attribute and indexing.
//		System.out.println(Text.getText());
//		

	}

}
