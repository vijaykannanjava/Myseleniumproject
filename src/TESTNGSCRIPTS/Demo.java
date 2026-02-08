package TESTNGSCRIPTS;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo {
//when we go for TestNG-- to overcome limitations or boundary of main methods and breaking the cliche's 
//of java because,we cannot perform multiple clearcut realtime operation outside the main method in a single class 
//but using  @test,@ kindaa stuffs we can perform or acheive  multiple operation without main method 
//that too using single class ,this is one of the prominent reason why we go for Test-NG ,here we can observe
//pin-point execution & test case details  details....._/\_.

	@Test
	public void asql() throws InterruptedException {
		System.out.println("sql");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		driver.quit();
	}

	@Test
	public void manualTesting() throws InterruptedException {
		System.out.println("MT");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("abc");
		Thread.sleep(3000);
		driver.quit();

	}

}
