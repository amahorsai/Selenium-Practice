package SeleniumCode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		
		WebElement DropDown = driver.findElement(By.id("dropdown-class-example"));
		Select selectdropdown=new Select(DropDown);
		Thread.sleep(2000);
        selectdropdown.selectByValue("option3");
		Thread.sleep(2000);
		selectdropdown.selectByVisibleText("Option2");
		Thread.sleep(2000);
		selectdropdown.selectByIndex(3);
		System.out.println(DropDown.isEnabled());
		System.out.println(DropDown.isDisplayed());
		System.out.println(DropDown.isSelected());
	}

}
