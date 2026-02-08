package Selenium7to9;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nestedframe {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/frames/nested?sublist=1");

		Thread.sleep(3000);
		driver.switchTo().frame(0).switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys("vijaykumar");

		driver.switchTo().defaultContent();

		driver.get("https://demoapps.qspiders.com/ui/frames/multiple?sublist=2");
		Thread.sleep(3000);

		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys("vijaykumar");
		driver.switchTo().parentFrame().switchTo().frame(1);
		driver.findElement(By.id("username")).sendKeys("vijaykumar");
		Thread.sleep(3000);
		driver.quit();

	}

}
