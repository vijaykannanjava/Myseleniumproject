package iframes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Framepractice2 {
	public static void main(String[] args) throws InterruptedException {
		 
		 WebDriver driver = new ChromeDriver();
	        driver.get("https://demoapps.qspiders.com/ui/frames/nestedWithMultiple?sublist=3");
	        driver.manage().window().maximize();
	        Thread.sleep(2000);
	        driver.switchTo().frame(0).switchTo().frame(0).switchTo().frame(0);
	        driver.findElement(By.id("email")).sendKeys("vijay");
	        driver.switchTo().parentFrame().switchTo().frame(1);
	        driver.findElement(By.id("password")).sendKeys("vijay");
	        driver.switchTo().parentFrame().switchTo().frame(2);
	        driver.findElement(By.id("confirm")).sendKeys("vijay");
	        driver.switchTo().parentFrame().switchTo().frame(3);
	        driver.findElement(By.id("submitButton")).click();
	        Thread.sleep(5000);
	        driver.quit();
	}
}
	       