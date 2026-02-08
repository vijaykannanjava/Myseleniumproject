package Selenium7to9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class getismethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		boolean displayed = driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']")).isDisplayed();
		System.out.println(displayed);
		
		boolean selected = driver.findElement(By.id("pollanswers-1")).isSelected();
		System.out.println(selected);
		
		boolean enabled = driver.findElement(By.id("vote-poll-1")).isEnabled();
		System.out.println(enabled);
		
		Thread.sleep(3000);
		driver.quit();
	}
}


