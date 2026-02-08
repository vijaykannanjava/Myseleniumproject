package Tekpyramidtask1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class tasktp {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		
		 driver.findElement(By.name("q")).sendKeys("iphone" +Keys.ENTER);
		 
		 //get all iphone names 
		  List<WebElement> productname = driver.findElements(By.xpath("//div[@class='RG5Slk']"));
		  
		  //get all iphone prices
		  List<WebElement> productprice = driver.findElements(By.xpath(("//div[@class='hZ3P6w DeU9vF']")));
		  
		  
		  System.out.println("-----iphones list with prices------");
		  
		  	int count = productname.size();
		  	System.out.println(count);
		  	
		  
		  	for (int i = 0; i < productname.size(); i++)
			{

				String pn = productname.get(i).getText();
				String pp = productprice.get(i).getText();

				System.out.println(pn + " ------------------ " + pp);
				
			}

			Thread.sleep(3000);
			driver.quit();
		}
	}
