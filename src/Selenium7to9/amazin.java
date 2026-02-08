package Selenium7to9;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class amazin {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.wonderla.com/");
		Thread.sleep(1000);

		Actions act = new Actions(driver);
		Thread.sleep(3000);
		WebElement e1 = driver.findElement(By.xpath("(//div[@tabindex='0'])[20]"));
		act.moveToElement(e1).click().perform();
		
		Thread.sleep(3000);
		driver.quit();
		



	}

}
