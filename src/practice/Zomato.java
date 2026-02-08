package practice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Zomato {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.zomato.com/");

		Actions act = new Actions(driver);

		WebElement e1 = driver.findElement(By.xpath("(//div[text()='Check it out'])[2]"));
		act.moveToElement(e1).click().perform();

		Set<String> ids = driver.getWindowHandles();
		for(String String:ids) {
			driver.switchTo().window(String);
		}
		
        Thread.sleep(2000);
		WebElement e2 = driver.findElement(By.xpath("//h1[text()=' Restaurants in Chennai']"));
		act.scrollToElement(e2).perform();
		
		WebElement e3 = driver.findElement(By.xpath("//h4[text()='Stairway to Nirvanaa']"));
		act.moveToElement(e3).click().perform();
		
		
		WebElement e4 = driver.findElement(By.xpath("//span[text()='Book a table']"));
		act.moveToElement(e4).click().perform();
		

		WebElement e5 = driver.findElement(By.xpath("//div[text()='3:30 PM']"));
		act.moveToElement(e5).click().perform();
		
		WebElement e6 = driver.findElement(By.xpath("(//div[@class='sc-bFADNz ddflKE'])[1]"));
		act.moveToElement(e6).click().perform();
		
		
		WebElement e7 = driver.findElement(By.xpath("(//span[text()='Proceed to cart'])[1]"));
		act.moveToElement(e7).click().perform();

	}

}
