package Selenium7to9;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class wonderlat1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.wonderla.com/");

		Actions act = new Actions(driver);
		// step1
		WebElement e1 = driver.findElement(By.xpath("//span[text()='Park']"));
		act.moveToElement(e1).perform();
		// step2
		Thread.sleep(1000);
		WebElement e2 = driver.findElement(By.xpath("(//span[text()='Chennai'])[1]"));
		act.moveToElement(e2).click().perform();

		// step3
		Thread.sleep(1000);
		WebElement e3 = driver.findElement(By.xpath("(//div[text()='Explore All Rides!'])[2]"));
		act.moveToElement(e3).click().perform();

		//@step4
		Thread.sleep(1000);
		WebElement e4 = driver.findElement(By.xpath("//div[text()='Ride details']"));
		act.moveToElement(e4).click().perform();

		//@step5
		Thread.sleep(1000);
		WebElement e5 = driver.findElement(By.xpath("//div[text()='Grab Your Tickets']"));
		act.moveToElement(e5).click().perform();
		
		Thread.sleep(2000);
		Set<String> ids = driver.getWindowHandles();
		for (String string : ids) {
			driver.switchTo().window(string);
		}
		
		
		//@step6
		Thread.sleep(1000);
		
		WebElement e6 = driver.findElement(By.xpath("//p[text()='chennai']"));
		act.moveToElement(e6).click().perform();
		
		//@step7
		WebElement e7 = driver.findElement(By.xpath("(//span[text()='4'])[1]"));
		act.moveToElement(e7).click().perform();
		
		WebElement e8 = driver.findElement(By.xpath("(//button[text()='Proceed'])[1]"));
		act.moveToElement(e8).click().perform();
		
		WebElement e9 = driver.findElement(By.xpath("//h4[text()='Regular Ticket']"));
		act.moveToElement(e9).click().perform();
		
		WebElement e10 = driver.findElement(By.xpath("(//button[text()='ADD'])[1]"));
		act.moveToElement(e10).click().perform();
		
		WebElement e11 = driver.findElement(By.xpath("//p[text()='proceed']"));
		act.moveToElement(e11).click().perform();
		
		
		WebElement e12 = driver.findElement(By.xpath("(//p[text()='SKIP'])[1]"));
		act.moveToElement(e12).click().perform();
		
		
		
		Thread.sleep(5000);
		driver.quit();
	}

}
