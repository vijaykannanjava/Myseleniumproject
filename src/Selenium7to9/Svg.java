package Selenium7to9;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Svg {
	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.name("q")).sendKeys("redmi");
		
		driver.findElement(By.xpath("//*[name()='svg'][1]")).click();
		//driver.findElement(By.xpath("//button[contains(@title,'Search for Products')"));
		Thread.sleep(3000);
		driver.quit();
	}

}
