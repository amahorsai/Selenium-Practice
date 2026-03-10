package SeleniumCode;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropDown {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		//Handling DropDown
		WebElement carsDropDown = driver.findElement(By.id("cars"));
		Select select = new Select(carsDropDown);
		boolean result = select.isMultiple();
		System.out.println("multiple select result is "+ result);
		
		System.out.println("===============use for each loop================");
		List<WebElement> allcars = select.getOptions();
		for(WebElement a:allcars)	
		{
			System.out.println(a.getText());
		}
		
		System.out.println("===========listIter==============");
		ListIterator<WebElement> lit = allcars.listIterator();
		while(lit.hasNext())
		{
			System.out.println(lit.next().getText());
		}
		System.out.println("===========Iterator==============");
		Iterator<WebElement> it = allcars.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next().getText());
		}
		System.out.println("==================================");
		select.selectByVisibleText("Volvo");
		Thread.sleep(1000);
		select.selectByIndex(3);
		Thread.sleep(1000);
		select.selectByValue("opel");
		
		//selectall Dropdown options
		List<WebElement> allselectedoptions = select.getAllSelectedOptions();
		for(WebElement a:allselectedoptions)
		{
			System.out.println(a.getText());
		}
		System.out.println("=====================");
		WebElement firstOptions = select.getFirstSelectedOption();
		System.out.println(firstOptions.getText());
		System.out.println("==============================");
		
		Thread.sleep(1000);
		//select.deselectByIndex(3);
		select.deselectAll();
		
	}

}
