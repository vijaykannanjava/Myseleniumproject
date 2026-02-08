package Selenium7to9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getCSSvalue {
	public static void main(String[] args) throws InterruptedException {
		  WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.facebook.com/");
	        
	        String css = driver.findElement(By.partialLinkText("Create new account")).getCssValue("font-size");
	        
	        System.out.println(css);
	        Thread.sleep(3000);
	        driver.quit();

		
	}

}
