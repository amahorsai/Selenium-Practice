package SeleniumCode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteRelativexpath {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Study for Absolute xpath
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/fieldset/label[2]/input")).click();

		// It is a absolute xpath
		// absolute xpath is also
		// start is / singale slash.
		// absolute xpath is to lengthy
		// and time consuming.
		// identity to html tree
		// diagram is difficult.
		// absolute x path is used
		// to navigate from root
		// parent to is immidate
		// child to achive absolute
		// xpath we need to use
		// '/'slash.
		// Absolute xpath is slow type of xpath to find out the webelement.
        // Absolute xpath aslo start (html/then child root/then child root/simenteniusly).
		// Study for Relative xpath

		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("jay");

		// It is a Relaive xpath it is easy to find out webelement quikly
		// It is also start // slash
		// relative xpath it is faster than absolute xpath.
	}

}
