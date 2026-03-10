package coverFoxPom_test;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilitiesMethods.CommonMethods;

public class CoverFoxAddressDetailsPage {
	//variable-->WebElement
	@FindBy(className = "mp-input-text") private WebElement pinCodeField;
	@FindBy(xpath = "//input[@id='want-expert']") private WebElement mobileNumberField;
	@FindBy(xpath = "//div[text()='Continue']") private WebElement continueButton;
	
	
	//constructor
	public CoverFoxAddressDetailsPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	//methods
	public void enterPinCode() throws EncryptedDocumentException, IOException {
		pinCodeField.sendKeys(CommonMethods.readDataFromExcel("coverfox", 0, 1));
		System.out.println("Entering the Pin Code ");
	}
	public void enterMobileNumber() throws EncryptedDocumentException, IOException {
		mobileNumberField.sendKeys(CommonMethods.readDataFromExcel("coverfox", 0, 2));
		System.out.println("Entering the mobile number");
	}
	public void clickOncontinueButton() {
		continueButton.click();
		System.out.println("Click on Continue Button");
	}
	

}
