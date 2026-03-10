package webTableReading;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eg2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/web-table-element.php");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		WebElement table = driver.findElement(By.xpath("//table[@class='dataTable']"));
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		System.out.println(rows.size());
		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.tagName("th"));
			if (cells.isEmpty()) {
				cells = row.findElements(By.tagName("td"));
			}
			for (WebElement cell : cells) {
				System.out.print(cell.getText() + "\t");
			}
			System.out.println();
		}
	}

}
