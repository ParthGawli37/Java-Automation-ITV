package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ImplicitWait {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = Browser.start();
		
		
		//
		driver.get(Browser.address("login", "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"));
		
//		Thread.sleep(30000); //java wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100)); //Implicit Wait
		
		WebElement edtUsername = driver.findElement(By.name("username"));
		WebElement edtPassword = driver.findElement(By.name("password"));
		WebElement btnLogin = driver.findElement(By.tagName("button"));
		
		edtUsername.sendKeys("Admin");
		edtPassword.sendKeys("admin123");
		btnLogin.click();
		
		Browser.close(driver);
		
	}

}
