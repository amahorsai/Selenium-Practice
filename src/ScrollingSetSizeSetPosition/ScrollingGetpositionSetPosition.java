package ScrollingSetSizeSetPosition;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingGetpositionSetPosition {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://vctcpune.com/");
		Thread.sleep(2000);
//		Point currentPosition = driver.manage().window().getPosition();
//		System.out.println(currentPosition);
//		Point point = new Point(-20,-100);
//		driver.manage().window().setPosition(point);
		
		Point currentPosition = driver.manage().window().getPosition();
		System.out.println(currentPosition);
		Point point = new Point(-90, 100);
		driver.manage().window().setPosition(point);
		
	}

}
