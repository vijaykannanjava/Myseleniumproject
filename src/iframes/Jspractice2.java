package iframes;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Jspractice2 {
	public static void main(String[] args) throws Exception {


		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.zomato.com/");

		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ele1 = driver.findElement(By.xpath("(//div[text()='Check it out'])[2]"));
		js.executeScript("arguments[0].scrollIntoView(true);", ele1);
		Thread.sleep(2000);
		ele1.click();

		Set<String> ids = driver.getWindowHandles();
		for (String string : ids) {
			driver.switchTo().window(string);
		}

		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.xpath("//h1[contains(text(),'Restaurants')]"));
		js.executeScript("arguments[0].scrollIntoView(true);", ele);

		driver.findElement(By.xpath("(//div[@class='jumbo-tracker'])[1]/div")).click();
		driver.findElement(By.xpath("(//span[text()='Book a table'])[1]")).click();
		driver.findElement(By.xpath("(//div[contains(@class,'hUuLZX')])[1]")).click();
		driver.findElement(By.xpath("(//div[contains(@class,'eseAyo')])[1]")).click();
		driver.findElement(By.xpath("//span[text()='Proceed to cart']")).click();
		
		Thread.sleep(2000);
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshot/zomatodec.png");
		FileHandler.copy(temp, dest);

		Thread.sleep(3000);
		driver.quit();

	}

}
