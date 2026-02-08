package Selenium7to9ExecutionTASK;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Bbctasknew {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.bbc.com/");
	Actions act = new Actions(driver);
	
	WebElement e1 = driver.findElement(By.xpath("(//a[@class='sc-5eaafc6a-4 cyljGc'])[1]"));
	//act.contextClick(e1).perform();
	
	//WebElement link = driver.findElement(By.linkText("News"));
	e1.sendKeys(Keys.CONTROL, Keys.ENTER);
	
	Thread.sleep(3000);
	Set<String> e2 = driver.getWindowHandles();
		for(String vijay:e2) {
			driver.switchTo().window(vijay);
		}
		
		
		//WebElement e3 = driver.findElement(By.xpath("(//a[text()='News'])[1]"));
		//act.moveToElement(e3).click().perform();
		
		WebElement e4 = driver.findElement(By.xpath("//h2[text()='Most watched']"));
		act.moveToElement(e4).click().perform();
		
		
}
}
		
		

