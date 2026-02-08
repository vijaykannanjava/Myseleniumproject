package Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Example1 {
	public static void main(String[] args) throws InterruptedException {

	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.get("https://www.facebook.com/r.php?entry_point=login");
	                
	    WebElement day = driver.findElement(By.id("day"));
	    Select sel = new Select(day);

	    sel.selectByIndex(6);
	    Thread.sleep(500);

	    sel.selectByValue("12");
	    Thread.sleep(500);

	    sel.selectByVisibleText("26");
	    Thread.sleep(500);

	    sel.selectByContainsVisibleText("2");

	    // sel.deSelectByContainsVisibleText("2");

	    Thread.sleep(3000);
	    driver.quit();
	}
}
