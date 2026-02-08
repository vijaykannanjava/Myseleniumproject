package Selenium7to9ExecutionTASK;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Paytmtask7to9 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://paytm.com/");

		Actions act = new Actions(driver);

		WebElement e1 = driver.findElement(By.xpath("//li[text()='Recharge & Bills']"));
		act.moveToElement(e1).perform();

		WebElement e2 = driver.findElement(By.xpath("(//a[text()='Mobile Recharge'])[1]"));
		act.moveToElement(e2).click().perform();

		Thread.sleep(2000);
		Set<String> ids = driver.getWindowHandles();
		for (String vijay : ids) {
			driver.switchTo().window(vijay);
		}

		driver.findElement(By.xpath("//input[@autocomplete=\"new-password\"]")).sendKeys("8610273867");

		WebElement e3 = driver.findElement(By.xpath("//img[@alt='close']"));
		act.moveToElement(e3).click().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("jio" + Keys.ENTER);

		driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys("chennai" + Keys.ENTER);

		driver.findElement(By.xpath("(//input[@autocomplete='new-password'])[2]")).sendKeys("3599" + Keys.ENTER);

		WebElement e4 = driver.findElement(By.xpath("//button[text()='Proceed to Recharge']"));
		act.moveToElement(e4).click().perform();
		

	}
}
