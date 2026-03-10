package utilitiesMethodsCalling;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import utilitiesMethods.CommonMethods;

public class Demo {

	public static void main(String[] args) throws InterruptedException, IOException {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		driver.get(CommonMethods.readDataFromPropertiesFile("coverFoxUrl"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

		// Homepage
		Thread.sleep(2000);
		WebElement getStartedButton = driver.findElement(By.xpath("//button[text()='Get Started']"));
		getStartedButton.click();

		// health-planPage
		Thread.sleep(2000);
		WebElement nextButton = driver.findElement(By.xpath("//div[text()=' Next ']"));
		nextButton.click();

		// member-detailsPage
		Thread.sleep(2000);
		WebElement ageDropDown = driver.findElement(By.id("Age-You"));
		Select select = new Select(ageDropDown);
		//select.selectByVisibleText(" 28 years ");
		select.selectByVisibleText(CommonMethods.readDataFromExcel("coverfox", 0, 0));
		driver.findElement(By.xpath("//div[@class='next-btn']")).click();

		// address-details
		Thread.sleep(2000);
		WebElement pinCodeField = driver.findElement(By.xpath("//input[@class='mp-input-text']"));
		//pinCodeField.sendKeys("431120");
		pinCodeField.sendKeys(CommonMethods.readDataFromExcel("coverfox", 0, 1));
		WebElement mobileNmField = driver.findElement(By.xpath("//input[@id='want-expert']"));
		//mobileNmField.sendKeys("8888888888");
		mobileNmField.sendKeys(CommonMethods.readDataFromExcel("coverfox", 0, 2));
		driver.findElement(By.xpath("//div[text()='Continue']")).click();

		// ResultPage
		Thread.sleep(5000);
		WebElement resultValue = driver.findElement(By.xpath("//div[contains(text(),'Health Insurance Plans')]"));
		System.out.println(resultValue.getText());
		
		CommonMethods.getScreenshot(driver, "coverfoxSS");

	}

}
