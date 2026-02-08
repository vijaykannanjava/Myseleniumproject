package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartPrice {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");

		driver.findElement(By.name("q")).sendKeys("tablets" + Keys.ENTER);
		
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

		Thread.sleep(3000);
		driver.quit();
	}
}
