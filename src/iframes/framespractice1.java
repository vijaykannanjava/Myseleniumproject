package iframes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class framespractice1 {
   

    	 public static void main(String[] args) throws InterruptedException {
    		 
    		 WebDriver driver = new ChromeDriver();
    	        driver.get("https://demoapps.qspiders.com/ui/frames/multiple?sublist=2");
    	        driver.manage().window().maximize();
    	        Thread.sleep(2000);

    	        // Switch to the SIGN UP frame — it's the first iframe (index 0)
    	        driver.switchTo().frame(0);

    	        // Enter Sign-Up details
    	        driver.findElement(By.id("username")).sendKeys("vijay");
    	        driver.findElement(By.id("password")).sendKeys("vijay");
    	        driver.findElement(By.id("confirmPassword")).sendKeys("vijay");

    	        // Click Sign-Up button
    	        driver.findElement(By.xpath("//button[text()='Sign Up']")).click();

    	        Thread.sleep(3000);
    	        driver.quit();
    	    }
    	}