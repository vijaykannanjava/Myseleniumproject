package iframes;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Jspractice {
	public static void main(String[] args)  throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://www.jio.com/");
		driver.findElement(By.id("jds-text")).click();

		driver.findElement(By.xpath("//div[contains(text(),'Prepaid')]")).click();
		JavascriptExecutor jse =(JavascriptExecutor) driver;
		jse.executeScript("window.scroll(0,600)");
		driver.findElement(By.xpath("//div[contains(text(),'View all plans')]")).click();
		jse.executeScript("window.scroll(0,200)");
		driver.findElement(By.xpath("//div[contains(text(),'Buy')]")).click();
		
		Robot r=new Robot();
		driver.findElement(By.xpath("//input[@type='tel']")).click();
		r.keyPress(KeyEvent.VK_8);
		r.keyRelease(KeyEvent.VK_8);
		r.keyPress(KeyEvent.VK_6);
		r.keyRelease(KeyEvent.VK_6);
		r.keyPress(KeyEvent.VK_1);
		r.keyRelease(KeyEvent.VK_1);
		r.keyPress(KeyEvent.VK_0);
		r.keyRelease(KeyEvent.VK_0);
		r.keyPress(KeyEvent.VK_2);
		r.keyRelease(KeyEvent.VK_2);
		r.keyPress(KeyEvent.VK_7);
		r.keyRelease(KeyEvent.VK_7);
		r.keyPress(KeyEvent.VK_3);
		r.keyRelease(KeyEvent.VK_3);
		r.keyPress(KeyEvent.VK_8);
		r.keyRelease(KeyEvent.VK_8);
		r.keyPress(KeyEvent.VK_6);
		r.keyRelease(KeyEvent.VK_6);
		r.keyPress(KeyEvent.VK_7);
		r.keyRelease(KeyEvent.VK_7);
		
		
		driver.findElement(By.xpath("//div[contains(text(),'Continue')]")).click();
		
		
	
		Thread.sleep(5000);
		//	jse.executeScript("window.scroll(0,1000)");
		//	Thread.sleep(5000);
		//	jse.executeScript("window.scroll(0,-1000)");
		//	Thread.sleep(3000);
		//	jse.executeScript("window.scroll(0,document.body.scrollHeight)");
		driver.quit();


	}

}
