package ScrollingSetSizeSetPosition;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingSetSizeSetPosition {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(2000);
		Point currentPosition = driver.manage().window().getPosition();
		System.out.println(currentPosition);
		Point point = new Point(-50,80);
		Thread.sleep(2000);
		driver.manage().window().setPosition(point);
		
		Dimension currentSize = driver.manage().window().getSize();
		System.out.println(currentSize);
		Dimension dimension = new Dimension(5000, 500);
		Thread.sleep(3000);
		driver.manage().window().setSize(dimension);
		
	}

}
