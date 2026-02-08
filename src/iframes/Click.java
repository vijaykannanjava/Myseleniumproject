package iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Click {
	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.oracle.com/database/technologies/oracle-database-software-downloads.html");

		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ele = driver.findElement(By.id("db_ee"));
		js.executeScript("arguments[].scrollIntoView(true);", ele);

		driver.findElement(By.xpath("//a[text()='ZIP'][]")).click();
		WebElement ele1 = driver.findElement(By.xpath("//a[text()='Download WINDOWS.X.db_home.zip']"));

		js.executeScript("arguments[].click();", ele);

		Thread.sleep(3000);
		driver.quit();


		}
}
