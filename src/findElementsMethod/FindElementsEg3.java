package findElementsMethod;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsEg3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		driver.findElement(By.name("q")).sendKeys("ama");
		Thread.sleep(2000);
		List<WebElement> searchResult = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]/li"));
		System.out.println(searchResult.size());
		
		// to print how many text are present

		for (WebElement s : searchResult) {
			System.out.println(s.getText());
		}

		String expected = "amazon customer care";

		for (WebElement s : searchResult) {
			String actualText = s.getText();
			if (actualText.equals(expected)) {
				s.click();
				break;
			}
		}

	}

}
