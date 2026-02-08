package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CssSelector {

	
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.wonderla.com/chennai");
        
        Actions act = new Actions(driver);
        //WebElement e3 = driver.findElement(By.xpath("(//div[text()='Explore All Rides!'])[2]"));
		//act.moveToElement(e3).click().perform();
        driver.get("https://www.wonderla.com/chennai/rides");
		
		//@step4
		WebElement e4 = driver.findElement(By.xpath(("//div[text()='Ride details'])[1]")));
		act.scrollToElement(e4).click().perform();


        Thread.sleep(9000);
        driver.quit();
    }
}