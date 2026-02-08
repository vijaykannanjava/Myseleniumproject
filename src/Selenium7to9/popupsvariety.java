package Selenium7to9;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class popupsvariety {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://vinothqaacademy.com/alert-and-popup/");
		//@step1
		driver.findElement(By.xpath("//button[text()='Alert Box']")).click();
		
		Alert pop= driver.switchTo().alert();
		System.out.println(pop.getText());
		pop.accept();
		Thread.sleep(3000);
		//@step2
		driver.findElement(By.xpath("//button[text()='Confirm Alert Box']")).click();
		driver.switchTo().alert().accept();
		driver.switchTo().alert().dismiss();
		
		
		//@step3
		driver.findElement(By.xpath("//button[text()='Prompt Alert Box']")).click();
		Alert pop1=driver.switchTo().alert();
		pop.sendKeys("vijay");
		Thread.sleep(3000);
		pop1.accept();
		
		driver.quit();
		
		
		
		
	}

}
