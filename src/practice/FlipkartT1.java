package practice;

import java.time.Duration;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartT1 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");

		driver.findElement(By.name("q")).sendKeys("iphone" + Keys.ENTER);

		List<WebElement> productnames = driver.findElements(By.xpath("//div[@class='RG5Slk']"));
		
		List<WebElement> productprices = driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']"));
		
		//int count = productnames.size();
		//System.out.println(count);

		for (int i = 0; i < productnames.size(); i++)
		{	
			String pp = productnames.get(i).getText();
			
			String pn = productprices.get(i).getText();

			System.out.println(pp + "-----------------" +pn);

		}

		driver.quit();


	}
}
