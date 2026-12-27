package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JSExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Setting the chrome driver path for Java project to locate
				WebDriver driver = Browser.start();
				
				
				//
				driver.get(Browser.address("practice", "https://testautomationpractice.blogspot.com/"));
				
				WebElement btnStart = driver.findElement(By.name("start"));
				WebElement txtAreaAddress = driver.findElement(By.id("textarea"));
				WebElement InkMerryMoon = driver.findElement(By.linkText("merrymoonmary"));
				
				JavascriptExecutor js = (JavascriptExecutor) driver;
//				js.executeScript("arguments[0].click();", btnStart);
//				js.executeScript("arguments[0].value='Kandivali, Mumbai';", txtAreaAddress);
				js.executeScript("arguments[0].scrollIntoView(true);", InkMerryMoon);
				InkMerryMoon.click();
		
				Browser.close(driver);
	}

}
