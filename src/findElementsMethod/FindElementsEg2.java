package findElementsMethod;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsEg2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.findElement(By.name("q")).sendKeys("Soft");
		Thread.sleep(1000);

		List<WebElement> searchresult = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]/li"));
		System.out.println(searchresult.size());

		for (WebElement s : searchresult) {
			System.out.println(s.getText());
		}

		String expected = "software developer";
		Thread.sleep(5000);
		for (WebElement s : searchresult) {
			String actual = s.getText();
			{
				if (actual.equals(expected))
					s.click();
				break;
			}
		}

	}

}
