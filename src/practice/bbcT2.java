package practice;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class bbcT2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.bbc.com/");

		Actions act = new Actions(driver);

		WebElement e1 = driver.findElement(By.xpath(("(//a[text()='News'])[1]")));
		//act.contextClick(e1).perform();

		e1.sendKeys(Keys.CONTROL,Keys.ENTER);

		Set<String> ids = driver.getWindowHandles();

		for(String vijay:ids ) {
			driver.switchTo().window(vijay);
		}
		WebElement e2 = driver.findElement(By.xpath("//h2[text()='Most watched']"));
		act.moveToElement(e2).perform();

		List<WebElement> e3 = driver.findElements(By.xpath("(//span[@class='sc-f341e442-1 iFCBEa'])"));
		List<WebElement> e4 = driver.findElements(By.xpath("(//h2[@class='sc-feaf8701-3 jOZGK'])"));

		for(int i=0 ;i<e3.size();i++) {

			String slno = e3.get(i).getText();
			String headlines = e4.get(i).getText();
			System.out.println("------NEWS HEADLINES-----");
			System.out.println(slno +"---------------"+headlines);
		}


		Thread.sleep(3000);
		driver.quit();
	}

}
