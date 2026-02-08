package Selenium7to9;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class click {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com");
		
		Thread.sleep(3000);
		Actions act=new Actions(driver);
		WebElement ele = driver.findElement(By.xpath("//a[text()='Messenger']"));
		//act.moveToElement(ele).click().perform();
		act.click(ele).perform();
		
		driver.get("https://www.flipkart.com");
		Thread.sleep(2000);
		//step1
		WebElement fashion = driver.findElement(By.xpath("//span[text()='Fashion']"));
		act.moveToElement(fashion).click().perform();
		
		//step2
		WebElement topwear = driver.findElement(By.xpath("//a[contains(text(),'Top Wear')]"));
		act.moveToElement(fashion).click(topwear).perform();
		
		Thread.sleep(3000);
		driver.quit();
	}
}
