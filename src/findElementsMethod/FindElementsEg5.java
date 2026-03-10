package findElementsMethod;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsEg5 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());

		// We have traversiing in links by use for,for each,iterator,listIterato.
		System.out.println("==============Use for each loop===========================");
		for (WebElement li : links) {
			System.out.println(li.getText());
		}
		System.out.println("==============Use Iterator===========================");
		Iterator<WebElement> it = links.iterator();
		while (it.hasNext()) {
			System.out.println(it.next().getText());
		}
		System.out.println("==============Use for loop===========================");
		for (int i = 0; i <= links.size() - 1; i++) {
			System.out.println(links.get(i).getText());
		}

	}

}
