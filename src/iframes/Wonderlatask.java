package iframes;

import java.awt.Robot;
import java.awt.AWTException;
import java.awt.Desktop.Action;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Wonderlatask {
	public static void main(String[] args) throws InterruptedException, IOException, AWTException {

		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		
		driver.get("https://www.wonderla.com/");
		 driver.findElement(By.linkText("Park")).click();
		Robot r = new Robot();
		//r.moveToElement(park).perform();


		 driver.wait();
	}
}