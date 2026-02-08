package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class bookmyshow {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.bookmyshow.com/");
		
		Actions act = new Actions(driver);
		
		WebElement e1 = driver.findElement(By.xpath("//p[text()='Chennai']"));
		act.moveToElement(e1).click().perform();
		
		WebElement e2 = driver.findElement(By.xpath("//div[text()='Sirai']"));
		act.moveToElement(e2).click().perform();
		
		WebElement e3 = driver.findElement(By.xpath("//span[text()='Book tickets']"));
		act.moveToElement(e3).click().perform();
		
		//blocked
		
		
		
	}

}
