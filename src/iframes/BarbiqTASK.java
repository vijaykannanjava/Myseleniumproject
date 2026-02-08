package iframes;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BarbiqTASK {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.barbequenation.com/");
		
		Actions act =new Actions(driver);
		
		WebElement e1 = driver.findElement(By.xpath("(//button[@aria-expanded='false'])[1]"));
		act.moveToElement(e1).click().perform();
		
		driver.findElement(By.xpath("//input[@placeholder='Search...']")).sendKeys("The Grand Mall Velachery" + Keys.ENTER);
	  
		WebElement e2 = driver.findElement(By.xpath("//li[text()='The Grand Mall Velachery']"));
		act.moveToElement(e2).click().perform();
		
		
	     WebElement e3 = driver.findElement(By.xpath("(//span[text()='Reserve Table'])[3]"));
	     act.moveToElement(e3).click().perform();
	     
	     WebElement e4 = driver.findElement(By.xpath("(//div[text()='Tue'])[1]"));
	     act.moveToElement(e4).click().perform();
	     
	     WebElement e5 = driver.findElement(By.xpath("//span[text()='6:30 PM']"));
	     act.moveToElement(e5).click().perform();
	     
	     WebElement e6 = driver.findElement(By.xpath("(//span[text()='Add'])[2]"));
	     act.moveToElement(e6).click().perform();
	     
	      WebElement e7 = driver.findElement(By.xpath("//span[text()='Proceed']"));
	      act.moveToElement(e7).click().perform();
	     
	     
		
	
	}

}
