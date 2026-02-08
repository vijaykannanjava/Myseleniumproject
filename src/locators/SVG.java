package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SVG {
		public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.flipkart.com");

		Thread.sleep(2000);

		// Search box
		driver.findElement(By.name("q")).sendKeys("iphone16");

		// Wait
		Thread.sleep(15000);

		// Click first SVG icon
		driver.findElement(By.xpath("(//*[name()='svg'])[1]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//*[name()='svg'])[30]")).click();
		// Click submit button
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		Thread.sleep(1000);
		driver.quit();
	}
}