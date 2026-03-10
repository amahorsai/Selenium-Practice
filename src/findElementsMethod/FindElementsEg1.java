package findElementsMethod;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsEg1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		//To print how many links are there.
		System.out.println(links.size());
		
		//I have print all links in console 
		Iterator<WebElement> it = links.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next().getText());
		}
		System.out.println("==============================================");
		for(WebElement l:links)
		{
			System.out.println(l.getText());
		}
		System.out.println("==============================================");
		ListIterator<WebElement> lit = links.listIterator();
		while(lit.hasNext())
		{
			System.out.println(lit.next().getText());
		}
		
		
	}

}
