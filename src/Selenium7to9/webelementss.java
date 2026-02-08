package Selenium7to9;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class webelementss {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		
		WebElement e1 = driver.findElement(By.xpath("//span[text()='Mobiles & Tablets']"));
		
	//	TakesScreenshot ts = (TakesScreenshot) driver;
	    File temp = e1.getScreenshotAs(OutputType.FILE);
	    File dest = new File("./screenshot/flipkart.png");
	    FileHandler.copy(temp, dest);
	    
	    Thread.sleep(3000);
	    driver.quit();
	    
	}
}
