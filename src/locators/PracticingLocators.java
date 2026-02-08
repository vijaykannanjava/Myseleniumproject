package locators;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticingLocators {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");

		driver.findElement(By.name("q")).sendKeys("mobiles" + Keys.ENTER);
		Thread.sleep(3000);
		driver.findElement(By.className("hbnjE2")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//option[@value='10000'][1]")).click();
		
		Thread.sleep(9000);
		
		List<WebElement> productNames = driver.findElements(By.xpath("//div[@class='RG5Slk']"));

		List<WebElement> productPrices = driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']"));
		
		
		int Count=productNames.size();
		System.out.println(Count);
		
		for (int i = 0; i < productNames.size(); i++)
		{

			String pn = productNames.get(i).getText();
			String pp = productPrices.get(i).getText();

			System.out.println(pn + " ------------------ " + pp);
			
		}
		
		driver.findElement(By.xpath("//a[@class='i2eZXn'][1]")).click();
		Thread.sleep(3000);
		driver.quit();
	}
}
