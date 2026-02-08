package Selenium7to9;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathINDDEP {

	public static void main(String[] args) throws InterruptedException {



		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("iphone" + Keys.ENTER);
		WebElement e1 = driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]/../../div[2]/div[1]/div/div"));
		System.out.println(e1.getText());				
		Thread.sleep(2000);
		driver.quit();


	}

}