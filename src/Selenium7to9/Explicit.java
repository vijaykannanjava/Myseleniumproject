package Selenium7to9;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicit {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");

		// object creation
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		// ExpectedCondition is a interface and ExpectedConditions is a class 
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys("ABC");

		Thread.sleep(3000);
		driver.quit();
	}
}
