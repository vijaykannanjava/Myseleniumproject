package Tekpyramidtask1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TheHindu {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.thehindu.com/");

		Actions act= new Actions(driver);

		WebElement e1 = driver.findElement(By.xpath("/html/body/header/div[1]/div/div[5]/a[9]"));
		act.moveToElement(e1).click().perform();
	}

}
