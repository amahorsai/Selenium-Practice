package coverFoxPom_test;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilitiesMethods.CommonMethods;


public class CoverFoxMemberDetailsPage {
	
	//variable-->WebElement
	@FindBy(id="Age-You") private WebElement ageDropDown;
	@FindBy(className = "next-btn") private WebElement nextButton2;
	
	//constructor
	public CoverFoxMemberDetailsPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	//methods
	public void handleAgeDropDown(String age) {
		CommonMethods.handleDropDownUsingVisibleText(ageDropDown, " "+ age +" years ");
	}
	
	public void clickOnNextButton() {
		nextButton2.click();
		System.out.println("click on next button");
	}
	
	

}
