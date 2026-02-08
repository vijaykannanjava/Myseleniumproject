package Selenium7to9;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dell {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.dell.com/");


	    Actions act = new Actions(driver);
        
	    WebElement e1 = driver.findElement(By.xpath("//span[text()='Computers & Accessories']"));
	    act.moveToElement(e1).click().perform();
	    
	    WebElement e2 = driver.findElement(By.xpath("//button[text()='Laptops']"));
	    act.moveToElement(e2).perform();
	    

	    WebElement e3 = driver.findElement(By.xpath("//a[text()='View All Laptops']"));
	    act.moveToElement(e3).click().perform();
	    
	   WebElement e4 = driver.findElement(By.xpath("//a[text()='Explore Options']"));
	   act.moveToElement(e4).click().perform();
	    
	   WebElement e5 = driver.findElement(By.xpath("(//a[@target=\"_blank\"])[6]"));
	   act.scrollToElement(e5).click().perform();
	    
	   Set<String> ids = driver.getWindowHandles();
	   for(String vijay:ids) {
		   driver.switchTo().window(vijay);
	   }
	    
	   
	   WebElement e6 = driver.findElement(By.xpath("(//a[text()='Feedback'])"));
	   act.moveToElement(e6).click().perform();
	   WebElement e7 = driver.findElement(By.xpath("(//a[text()=' Buy Now '])[2]"));
	   act.moveToElement(e7).click().perform();

	}

}
