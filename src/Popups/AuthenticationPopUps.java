package Popups;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticationPopUps {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.get("https://guest:guest@jigsaw.w3.org/HTTP/Basic/");
		Thread.sleep(5000); 
		
		//Note:-- this type of Popup also use in Orgnation;
		//https://jigsaw.w3.org/HTTP/Basic/
        //Username: guest
        //Password: guest
	}
}
