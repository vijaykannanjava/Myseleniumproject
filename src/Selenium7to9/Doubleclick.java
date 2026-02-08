package Selenium7to9;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Doubleclick {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		Thread.sleep(3000);
		Actions act= new Actions(driver);
		WebElement right = driver.findElement(By.xpath("//span[text()='right click me']"));
		
		//act.contextClick(right).perform();
		//Thread.sleep(3000);
		
		WebElement doubleele = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		act.doubleClick(doubleele).perform();
		Thread.sleep(3000);
		driver.quit();
	}

}
