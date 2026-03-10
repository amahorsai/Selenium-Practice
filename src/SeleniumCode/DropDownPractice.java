package SeleniumCode;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownPractice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/reg/");
		Thread.sleep(1000);
		
		WebElement dayfield = driver.findElement(By.id("day"));
		Select selectday = new Select(dayfield);
		selectday.selectByVisibleText("5");
		Thread.sleep(1000);
		selectday.selectByValue("8");
		Thread.sleep(1000);
		selectday.selectByIndex(7);
		Thread.sleep(1000);

		System.out.println("===Check all day present in dayfiled for use in loops iterator,listIterator=====");
		// for each loop
		System.out.println("============for each loop======================");
		List<WebElement> allDays = selectday.getOptions();
		for (WebElement a : allDays) {
			System.out.println(a.getText());
		}
		System.out.println(selectday.isMultiple());   //false because this dropdown is not multiselect.

		// For loop
		System.out.println("=============for loop=========================");
		for (int i = 0; i <= allDays.size() - 1; i++) {
			System.out.println(allDays.get(i).getText());
		}
		// Iterator
		System.out.println("===========Iterator===========================");
		Iterator<WebElement> it = allDays.iterator();
		while (it.hasNext()) {
			System.out.println(it.next().getText());
		}
		// ListItearator
		System.out.println("============list Iterator=====================");
		ListIterator<WebElement> lit = allDays.listIterator();
		while (lit.hasNext()) {
			System.out.println(lit.next().getText());
		}
		System.out.println("==============================");

		System.out.println("===Check all month present in monthfiled for use in loops iterator,listIterator=====");
		WebElement monthfield = driver.findElement(By.id("month"));
		Select selectmonth = new Select(monthfield);
		selectmonth.selectByVisibleText("Aug");
		selectmonth.selectByValue("8");
	    selectmonth.selectByIndex(7);

		List<WebElement> allmonth = selectmonth.getOptions();
		System.out.println("=============for each loop=====================");
		for (WebElement m : allmonth) {
			System.out.println(m.getText());
		}

		System.out.println("=============for loop=======================");
		for (int i = 0; i <= allmonth.size() - 1; i++) {
			System.out.println(allmonth.get(i).getText());
		}
		System.out.println("=============Iterator=======================");
		Iterator<WebElement> IT = allmonth.iterator();
		while (IT.hasNext()) {
			System.out.println(IT.next().getText());
		}
		System.out.println("=============list Iterator====================");
		ListIterator<WebElement> LIT = allmonth.listIterator();
		while (LIT.hasNext()) {
			System.out.println(LIT.next().getText());
		}
		System.out.println("===============================");

		WebElement yearfield = driver.findElement(By.id("year"));
		Select selectyear = new Select(yearfield);
	    selectyear.selectByVisibleText("1996");
		List<WebElement> allyear = selectyear.getOptions();
		for(int i=0;i<=allyear.size()-1;i++)
		{
			System.out.println(allyear.get(i).getText());
		}
		
		System.out.println(yearfield.isDisplayed());
		System.out.println(yearfield.isEnabled());
		System.out.println(yearfield.isSelected());

	}

}
