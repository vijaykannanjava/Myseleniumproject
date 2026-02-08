package Selenium7to9;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getariarole {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		@Nullable
		String ariaRole = driver.findElement(By.id("pass")).getAriaRole();
		System.out.println(ariaRole);
		
		@Nullable
		String accessibleName = driver.findElement(By.id("email")).getAccessibleName();
		System.out.println(accessibleName );
		
		Thread.sleep(3000);
		driver.quit();
		
	}
}
	
