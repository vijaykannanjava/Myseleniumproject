package Tekpyramidtask1;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2intasks {
	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
        
		String flipkartid = driver.getWindowHandle();
		
		
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_N);
		r.keyPress(KeyEvent.VK_CONTROL);
		
		Thread.sleep(1000);
		Set<String> ids = driver.getWindowHandles();
		ids.remove(flipkartid);
		for (String vijay: ids) {
			driver.switchTo().window(vijay);
			driver.get("https://www.amazon.com/");
		}
		
		String amazonid = driver.getWindowHandle();
		
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_N);
		r.keyPress(KeyEvent.VK_CONTROL);
		
	   Thread.sleep(1000);
	   Set<String> ids1 = driver.getWindowHandles();
	   ids1.remove(amazonid);
	   ids1.remove(flipkartid);
	   for(String vijay:ids1) {
		   driver.switchTo().window(vijay);
		   driver.get("https://www.jio.com/"); 
	   }
	   
	   Thread.sleep(1000);
	   Set<String> ids2 = driver.getWindowHandles();
	   
	   for(String vijay:ids2) {
		   driver.switchTo().window(vijay);
		   
		String title = driver.getTitle();
		   if(title.contains("Amazon")) {
			   Thread.sleep(3000);
			   driver.close();
		   }
	   }
		   }
	   
	   
	   
	}
