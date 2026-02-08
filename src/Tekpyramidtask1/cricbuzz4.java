package Tekpyramidtask1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class cricbuzz4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.cricbuzz.com/");
		
		
		Actions act= new Actions(driver);
		
		WebElement e1 = driver.findElement(By.xpath("//a[text()='News']"));
		act.moveToElement(e1).perform();
		
		WebElement e2 = driver.findElement(By.xpath("//a[text()='Topics']"));
		act.moveToElement(e2).click().perform();
		
		//WebElement e3 = driver.findElement(By.xpath("//h3[text()='Indian Premier League, 2008']"));
		//act.moveToElement(e3).click().perform();
		
		String text = driver.findElement(By.xpath("//h3[text()='Indian Premier League, 2008']")).getText();
		System.out.println(text);
		
		Thread.sleep(3000);
		driver.quit();
		}
}

