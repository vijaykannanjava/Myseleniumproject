package Selenium7to9;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class DraganddropBY {
 public static void main(String[] args)throws InterruptedException {
	 WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		
		Actions act = new Actions(driver);
		driver.findElement(By.name("q")).sendKeys("Iphone"+Keys.ENTER);
		
		WebElement ele= driver.findElement(By.xpath("(//div[@class='G12X4V'])[1]"));
		act.dragAndDropBy(ele, 50, 0).perform();
		Thread.sleep(3000);
		driver.quit();
		
 }
}
	



