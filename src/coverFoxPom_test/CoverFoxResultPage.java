package coverFoxPom_test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxResultPage {
	//variable-->webElement
	@FindBy(xpath = "//div[contains(text(),'Health Insurance Plans')]") private WebElement totalPlans;
	
	//constructor
	public CoverFoxResultPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//methods
	public void totalInsurancePlan() {
		totalPlans.getText();
		System.out.println("Displaying Total Health Insurance Plan");
	}

}
