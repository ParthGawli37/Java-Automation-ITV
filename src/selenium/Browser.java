package selenium;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/** Opens and closes Chrome for every program in this package. */
class Browser {

	/** Selenium finds the driver that matches the installed Chrome. Add -Dheadless=true to hide the browser. */
	static WebDriver start() {
		ChromeOptions options = new ChromeOptions();
		if(isHeadless()) {
			options.addArguments("--headless=new", "--window-size=1920,1080");
		}
		WebDriver driver = new ChromeDriver(options);
		if(!isHeadless()) {
			driver.manage().window().maximize();
		}
		return driver;
	}

	/** The practice page bundled with this project, or the live address with -Dsite=live. */
	static String address(String demoPage, String liveUrl) {
		return "live".equals(System.getProperty("site")) ? liveUrl : DemoSite.url() + "/" + demoPage;
	}

	/** Leaves the last page on screen for a moment, then closes the browser. */
	static void close(WebDriver driver) {
		try {
			if(!isHeadless()) {
				Thread.sleep(Duration.ofSeconds(2).toMillis());
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} finally {
			driver.quit();
		}
	}

	private static boolean isHeadless() {
		return Boolean.getBoolean("headless");
	}

}
