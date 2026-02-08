package iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {


	    public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://www.w3schools.com/html/html5_draganddrop.asp");

	        Actions act = new Actions(driver);

	        WebElement src = driver.findElement(By.id("img1"));
	        WebElement dest = driver.findElement(By.id("div2"));

	         act.dragAndDrop(src, dest).perform();
	         
	       // act.clickAndHold(src).pause(5000).release(dest).perform();

	        Thread.sleep(3000);
	        driver.quit();
	    }
	}


