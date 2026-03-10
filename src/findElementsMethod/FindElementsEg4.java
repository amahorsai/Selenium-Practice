package findElementsMethod;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsEg4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		Thread.sleep(1000);

		// find locator for search bar and send the text using sendKeys method
		driver.findElement(By.name("q")).sendKeys("Diwali gift");
		Thread.sleep(1000);

		// find locator/xpath for all suggestion text by using findElements method
		// (ul=unOrderList,li=List item)

		List<WebElement> searchResult = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]/li"));
		System.out.println(searchResult.size());

		// I have check the all Text Present in Search Suggetion box
		for (WebElement s : searchResult) {
			System.out.println(s.getText());
		}

		String expectedText = "diwali gift hamper ideas";
		
		for (WebElement s : searchResult) {
			String actualText = s.getText();
			if (actualText.equals(expectedText)) {
				s.click();
				break;
			}
		}

	}

}
