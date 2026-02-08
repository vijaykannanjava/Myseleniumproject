package Tekpyramidtask1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;



public class ZEE5 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.get("https://www.zee5.com/");
	    
	    driver.findElement(By.id("searchInput")).sendKeys("kerala story"+ Keys.ENTER);
	    
	    Actions act = new Actions(driver);
	    Thread.sleep(3000);
	    WebElement e1 = driver.findElement(By.xpath("//div[text()='Watch']"));
	    act.moveToElement(e1).click().perform();
	    Thread.sleep(10000);
	    WebElement e2 = driver.findElement(By.xpath(("(//button[@aria-expanded='false'])[6]")));
	    act.moveToElement(e2).click().perform();
	    
	    WebElement e3 = driver.findElement(By.xpath("//span[text()='SD - 576p']"));
	    act.scrollToElement(e3).click().perform();
	    
	   //Select dropdown = new Select(e3) ;
	   
	}
}