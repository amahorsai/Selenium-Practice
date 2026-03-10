package webTableReading;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eg1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(4000));
		// we have find single table locator
		WebElement table = driver.findElement(By.cssSelector("table[name='courses']"));
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		System.out.println("Number of rows in table " + rows.size());
		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.tagName("td"));
			if (cells.isEmpty()) {
				cells = row.findElements(By.tagName("th"));

			}
			for (WebElement cell : cells) {
				System.out.print(cell.getText() + " \t");
			}
			System.out.println();
		}

	}

}
