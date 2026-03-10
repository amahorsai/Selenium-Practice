package ScrollingSetSizeSetPosition;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSet {

	public static void main(String[] args) throws InterruptedException {
		//Example of getPosition,setPosition.
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(2000);
		
		Point currentPosition = driver.manage().window().getPosition();
		System.out.println(currentPosition);
		Point point = new Point(-50,60);
		driver.manage().window().setPosition(point);
		
		//Example of getSize,setSize.
		Thread.sleep(2000);
		Dimension currentSize = driver.manage().window().getSize();
		System.out.println(currentSize);
		Dimension dimension = new Dimension(500,250);
		driver.manage().window().setSize(dimension);
		
		

	}

}
