package Selenium7to9;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandles {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		
		String id =driver.getWindowHandle();
		System.out.println(id);
		
		driver.findElement(By.name("q")).sendKeys("iphone"+Keys.ENTER);
		driver.findElement(By.xpath("//div[@class=\"RG5Slk\"][1]")).click();
		Thread.sleep(3000);
		System.out.println();
		
		
		
		Set<String> ids = driver.getWindowHandles();
		ids.remove(id);
		for(String vijay:ids)
		{
		System.out.println(vijay);
		driver.switchTo().window(vijay);
		}
		
		driver.findElement(By.xpath("//button[text()='Buy Now']")).click();
		
		Thread.sleep(3000);
		driver.quit();
	}
}
	
		
		
		
	