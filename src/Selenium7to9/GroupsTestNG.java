package Selenium7to9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GroupsTestNG {
	
	@Test(groups="smoke")
	public void register() throws InterruptedException{
		System.out.println("Register");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.quit();
	}
	
	@Test(groups="system")
	public void delete() throws InterruptedException{
		System.out.println("Delete");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		
		driver.quit();
	}
		
		
		
		
		
		
	}


