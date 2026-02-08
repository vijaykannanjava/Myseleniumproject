package Selenium7to9;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class propertyfile {

	public static void main(String[] args) throws IOException, InterruptedException {
		FileInputStream fis =new FileInputStream("./data/testDateM14.PROPERTIES");
		Properties pro = new Properties();
		pro.load(fis);
	//String vijay= pro.getProperty("url");
		//System.out.println(vijay);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(pro.getProperty("url"));
		Thread.sleep(3000);
		driver.findElement(By.name("username")).sendKeys(pro.getProperty("username"));
		driver.findElement(By.name("password")).sendKeys(pro.getProperty("password"));
		
		Thread.sleep(3000);
		driver.quit();
		
			
	}
}
