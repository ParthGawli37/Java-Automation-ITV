package selenium;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = Browser.start();
		
		
		//
		driver.get(Browser.address("loader", "https://www.webdriveruniversity.com/Ajax-Loader/index.html"));
		
		Wait<WebDriver> wait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(20))
				.pollingEvery(Duration.ofSeconds(1))
				.ignoring(NoSuchElementException.class);
		
		wait.until(d -> d.findElement(By.id("button1")).isDisplayed());     
		driver.findElement(By.id("button1")).click();
		System.out.println("Button clicked");
		
		
		Browser.close(driver);
		
	}

}
