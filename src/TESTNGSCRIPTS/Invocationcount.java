package TESTNGSCRIPTS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Invocationcount {
	@Test(priority = 1)
	public void login() throws InterruptedException {
		System.out.println("Login");
		}
	@Test(priority = 0, invocationCount = 5)
	public void register() throws InterruptedException {
		System.out.println("Register");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		driver.quit();
	}
 @Test(priority = 2)
	public void delete() throws InterruptedException{
		System.out.println("Delete");
	}
}
