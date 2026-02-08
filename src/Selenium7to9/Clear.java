package Selenium7to9;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Clear {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	Thread.sleep(1000);
	WebElement ele = driver.findElement(By.id("email"));
	ele.sendKeys("abc");
	ele.clear();
	Thread.sleep(3000);
	driver.quit();
}
}
