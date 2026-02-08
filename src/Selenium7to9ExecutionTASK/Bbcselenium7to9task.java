package Selenium7to9ExecutionTASK;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Bbcselenium7to9task {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.bbc.com/");
		Actions act = new Actions(driver);
		
		WebElement e1 = driver.findElement(By.xpath("(//a[@class='sc-5eaafc6a-4 cyljGc'])[1]"));
		act.moveToElement(e1).click().perform();
		
		WebElement e2 = driver.findElement(By.xpath("//h2[text()='Most watched']"));
		act.moveToElement(e2).perform();
		
		List<WebElement> Newsheadlines = driver.findElements(By.xpath("//h2[@class='sc-fa814188-3 jUsHtI']"));
		
		System.out.println("------Headlines--------");
		
		for (int i=0; i< Newsheadlines.size(); i++) {
			
			String text = Newsheadlines.get(i).getText();
			System.out.println(text);
			
		}
		
		
	}

}
