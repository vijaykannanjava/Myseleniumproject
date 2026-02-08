package Tekpyramidtask1;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class cricbuzz5 {
	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.cricbuzz.com/");

		Actions act = new Actions(driver);
		//@step1
		WebElement e1 = driver.findElement(By.xpath("(//a[@class='flex gap-4'])[3]"));
		act.moveToElement(e1).click().perform();

		//@step2
		//Thread.sleep(2000);
		WebElement e2 = driver.findElement(By.xpath("(//a[@class='flex gap-4'])[4]"));
		act.moveToElement(e2).click().perform();

		//step3
		WebElement e3 = driver.findElement(By.xpath("(//a[@class='flex gap-4'])[5]"));
		act.moveToElement(e3).click().perform();

		//step4
		WebElement e4 = driver.findElement(By.xpath("(//a[@class='flex gap-4'])[6]"));
		act.moveToElement(e4).click().perform();

		
			
		Set<String> ids = driver.getWindowHandles();
		
		for(String vijay:ids) {
			driver.switchTo().window(vijay);

			// close only Twitter tab
			if (driver.getCurrentUrl().contains("twitter")
					|| driver.getCurrentUrl().contains("x.com")) {
				driver.close();
				break;
			}
		}





	}


	}

