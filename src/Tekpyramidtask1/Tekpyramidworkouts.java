package Tekpyramidtask1;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tekpyramidworkouts {
	

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.airtel.com/");

		String airtelid = driver.getWindowHandle();

		Robot r= new Robot();

		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_N);
		r.keyPress(KeyEvent.VK_CONTROL);

		Thread.sleep(1000);
		
		
		Set<String> ids = driver.getWindowHandles();
		ids.remove(airtelid);
		for(String vijay:ids) {
			driver.switchTo().window(vijay);
			driver.get("https://www.oneplus.in/");
            }
		
		String oneplusid = driver.getWindowHandle();
		

		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_CONTROL);
		
		Set<String> ids2 = driver.getWindowHandles();
		ids2.remove(oneplusid);
		ids2.remove(airtelid);
		for(String vijay:ids2) {
			driver.switchTo().window(vijay);
			driver.get("https://www.apple.com/");
			}
		
         Set<String> ids3 = driver.getWindowHandles();
         for(String vijay : ids3) {
        	 driver.switchTo().window(vijay);
        	 String title = driver.getTitle();
			if(title.contains("Airtel")) {
				Thread.sleep(1000);
				driver.close();
			}
        	 
         }
	}
}

