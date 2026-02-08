package iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class Sendkeys {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");

		Actions act = new Actions(driver);
		WebElement ele = driver.findElement(By.name("email"));

		act.sendKeys(ele, "Books").keyDown(Keys.TAB).keyUp(Keys.TAB)
		.sendKeys("ABC")
		.perform();
	
		Thread.sleep(3000);
		driver.quit();
	}
}