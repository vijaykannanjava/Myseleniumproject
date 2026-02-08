package Selenium7to9;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
//MOUSEHOVER
public class Actionclass {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.FLIPKART.com");
		
		Thread.sleep(3000);
		Actions act= new Actions(driver);
		WebElement ele = driver.findElement(By.xpath("//span[text()='Login']"));
		
		act.moveToElement(ele).perform();
		//act.moveToLocation(ele.getLocation().getX(),ele.getLocation().getY()).perform();
		//act.moveByOffset(ele.getLocation().getX(),ele.getLocation().getY()).perform();
		Thread.sleep(3000);
		driver.quit();
	}
}

