package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagName {

	    public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.facebook.com/");
            Thread.sleep(1000);
	        //driver.findElement(By.tagName("button")).click();

	       List<WebElement> tag = driver.findElements(By.tagName("input"));

	       // System.out.println(tag.size());

	        tag.get(2).sendKeys("ABC");
	      


	        Thread.sleep(3000);
	        System.out.println(tag.size());
	        
	        driver.quit();
	    }
	}


