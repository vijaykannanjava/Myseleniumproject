package Tekpyramidtask1;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class multiplewidowactions {
	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.netflix.com/");

		String NETID = driver.getWindowHandle();

		Robot r = new Robot();

		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_CONTROL);

		Thread.sleep(2000);
		Set<String> ids = driver.getWindowHandles();
		ids.remove(NETID);
		for(String vijay:ids) {
			driver.switchTo().window(vijay);
			driver.get("https://www.sonyliv.com/");
		}

		String SONYID = driver.getWindowHandle();

		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_CONTROL);

		Set<String> ids1 = driver.getWindowHandles();
		ids1.remove(NETID);
		ids1.remove(SONYID);
		for(String vijay:ids1) {
			driver.switchTo().window(vijay);
			driver.get("https://www.jiocinema.com/");
		}

		Set<String> ids2 = driver.getWindowHandles();
		for(String vijay:ids) {
			driver.switchTo().window(vijay);


			String title = driver.getTitle();
			if(title.contains("Sony")) {
				Thread.sleep(1000);
				driver.close();
				
			}
		}
	}
}