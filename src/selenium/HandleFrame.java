package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HandleFrame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Setting the chrome driver path for Java project to locate
		WebDriver driver = Browser.start();
				
				
				//
		driver.get(Browser.address("frames", "https://qaplayground.dev/apps/iframe/"));
		
		
		driver.switchTo().frame("frame1");
		driver.switchTo().frame("frame2");
		
		WebElement btnClickMe = driver.findElement(By.xpath("//a[text()='Click Me']"));
		btnClickMe.click();
		
		driver.switchTo().defaultContent();
		
		Browser.close(driver);
		
	}

}
