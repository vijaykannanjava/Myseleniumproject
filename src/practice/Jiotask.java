package practice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class Jiotask {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.jio.com/");
		
		driver.findElement(By.id("jds-text")).click();
		driver.findElement(By.xpath("//div[text()='Prepaid']")).click();
		
		Actions act =new Actions(driver);
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//div[text()='Buy'])[3]")).click();
		driver.findElement(By.xpath("//input[@type=\"tel\"]")).sendKeys("8610273867");
		driver.findElement(By.xpath("//div[text()='Continue']")).click();
		WebElement v = driver.findElement(By.xpath("//div[@class='css-kon8t6']"));
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp =v.getScreenshotAs(OutputType.FILE);
		File dest= new File("./VS1/JIO.png");
		FileHandler.copy(temp, dest);
		

	}

}
