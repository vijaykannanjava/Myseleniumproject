package iframes;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tabwindowcontrol {
	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.flipkart.com");

		driver.findElement(By.name("q")).sendKeys("iphone" + Keys.ENTER);
		driver.findElement(By.xpath("(//div[@class='RGSS1k'])[1]")).click();
        Thread.sleep(2000);

		String id = driver.getWindowHandle();
		System.out.println(id);
		System.out.println();

		Set<String> ids = driver.getWindowHandles();
		ids.remove(id);

		for (String string : ids) {
			driver.switchTo().window(string);
			System.out.println(string);
		}
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='buy now']")).click();
	}
}


