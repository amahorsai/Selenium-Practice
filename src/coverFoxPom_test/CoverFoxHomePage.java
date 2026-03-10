package coverFoxPom_test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxHomePage {
	
	//variables-->Webelement
	@FindBy(xpath="//button[text()='Get Started']") private WebElement getStartedButton;
	
	//constructor
	
	public CoverFoxHomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	//methods
	public void clickOnGetStartedButton() {
		getStartedButton.click();
		System.out.println("click on getStarted Button");
		
	}
	
	
	

}
