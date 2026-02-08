package Selenium7to9;

import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class chilewindows {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://secure.indeed.com/");
		
		String id =driver.getWindowHandle();
		System.out.println(id);
		System.out.println();
		
		driver.findElement(By.xpath("//a[text()='Sign in']")).click();
		driver.findElement(By.xpath("//button[@id='login-google-button']")).click();
		driver.findElement(By.xpath("//button[@id='apple-signin-button']")).click();
		Thread.sleep(3000);
		
		Set<String> ids = driver.getWindowHandles();
		for(String vijay:ids) {
			System.out.println(vijay);
			driver.switchTo().window(vijay);
			Thread.sleep(3000);
			@Nullable
			String title = driver.getTitle();
			if(title.contains("apple")) {
				driver.findElement(By.id("account_name_text_field")).sendKeys("hello");
				break;
			}
		}
		
		
		
		
        
	}
}
