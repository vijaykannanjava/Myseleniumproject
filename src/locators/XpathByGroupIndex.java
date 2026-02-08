package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByGroupIndex {
	 public static void main(String[] args) throws InterruptedException {

	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/");

	        driver.findElement(By.xpath("(//span[@class='cart-label'])[1]")).click();

	        Thread.sleep(3000);
	        driver.quit();
	    }
	}


