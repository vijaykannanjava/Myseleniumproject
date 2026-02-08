package iframes;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Framespractice4 {


	
	    public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://www.flipkart.com/");

	        Actions act = new Actions(driver);
	        WebElement ele = driver.findElement(By.xpath("//span[text()='Login']"));

	        act.moveToElement(ele).perform();
	        // act.moveToLocation(ele.getLocation().getX(), ele.getLocation().getY()).perform();
	        // act.moveByOffset(ele.getLocation().getX(), ele.getLocation().getY()).perform();

	        Thread.sleep(3000);
	        driver.quit();
	        
	    }
	}


