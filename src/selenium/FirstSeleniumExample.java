package selenium;

import org.openqa.selenium.WebDriver;

public class FirstSeleniumExample {

	public static void main(String[] args) {
		
		//Setting the chrome driver path for Java project to locate
		WebDriver driver = Browser.start();
		
		
		//
		driver.get(Browser.address("practice", "https://testautomationpractice.blogspot.com/"));
		
		driver.navigate().to(Browser.address("login", "https://www.google.com/"));
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
		
//		driver.quit();
		
		Browser.close(driver);
		
	}

}
