package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HandleAlerts {

	public static void main(String[] args) {
		//Setting the chrome driver path for Java project to locate
		WebDriver driver = Browser.start();
		
		
		//
		driver.get(Browser.address("practice", "https://testautomationpractice.blogspot.com/"));
		
		WebElement btnSimpleAlert = driver.findElement(By.id("alertBtn"));
		WebElement btnConfirmAlert = driver.findElement(By.id("confirmBtn"));
		WebElement btnPromptAlert = driver.findElement(By.id("promptBtn"));
		
		btnSimpleAlert.click();
		
		Alert at = driver.switchTo().alert();
		System.out.println(at.getText());
		at.accept();
		
		btnConfirmAlert.click();
		System.out.println(at.getText());
		at.dismiss();
		
		btnPromptAlert.click();
		System.out.println(at.getText());
		at.sendKeys("Parth Gawli");
		at.accept();
		
		Browser.close(driver);
		
	}

}
