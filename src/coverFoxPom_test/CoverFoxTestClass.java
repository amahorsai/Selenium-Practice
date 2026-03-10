package coverFoxPom_test;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import utilitiesMethods.CommonMethods;

public class CoverFoxTestClass {

	public static void main(String[] args) throws IOException, InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		driver.get(CommonMethods.readDataFromPropertiesFile("coverFoxUrl"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(4000));
		
		CoverFoxHomePage coverFoxHomePage = new CoverFoxHomePage(driver);
		coverFoxHomePage.clickOnGetStartedButton();
		
	    Thread.sleep(2000);
		CoverFoxHealthPlanPage coverFoxHealthPlanPage = new CoverFoxHealthPlanPage(driver);
		coverFoxHealthPlanPage.clickOnNextButton();
		
		Thread.sleep(2000);
		CoverFoxMemberDetailsPage coverFoxMemberDetailsPage = new CoverFoxMemberDetailsPage(driver);
		coverFoxMemberDetailsPage.handleAgeDropDown("29");
		coverFoxMemberDetailsPage.clickOnNextButton();
		
		Thread.sleep(2000);
		CoverFoxAddressDetailsPage coverFoxAddressDetailsPage = new CoverFoxAddressDetailsPage(driver);
		coverFoxAddressDetailsPage.enterPinCode();
		coverFoxAddressDetailsPage.enterMobileNumber();
		coverFoxAddressDetailsPage.clickOncontinueButton();
		
		Thread.sleep(2000);
		CoverFoxResultPage coverFoxResultPage = new CoverFoxResultPage(driver);
		coverFoxResultPage.totalInsurancePlan();
		
		Thread.sleep(2000);
		CommonMethods.getScreenshot(driver, "CoverFoxScreenshot");
		Thread.sleep(4000);
		//driver.quit();
				

	}

}
