package iframes;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Datadriventesting {
	public static void main(String[] args) throws IOException, InterruptedException {
		FileInputStream FIS = new FileInputStream("./data/vijayfiles.properties");
		Properties pro = new Properties();
		pro.load(FIS);
		
		WebDriver driver = new ChromeDriver();
		driver.get(pro.getProperty("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.findElement(By.name("username")).sendKeys(pro.getProperty("un"));
		Thread.sleep(3000);
		driver.quit();
	
		
		
	}

}
