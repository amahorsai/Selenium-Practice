package ScrollingSetSizeSetPosition;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingGetSizeSetSize {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://vctcpune.com/");
		Thread.sleep(2000);
		
		Dimension currentSize = driver.manage().window().getSize();
		System.out.println(currentSize);
		//Dimension dimension = new Dimension(2000, 500);
		Dimension dimension = new Dimension(9000,550);  
		driver.manage().window().setSize(dimension);
		
		
	}

}
