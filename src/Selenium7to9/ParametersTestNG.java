package Selenium7to9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersTestNG {
		
//	@Parameters({"baseUrl","username"})
	@Test
	public void parameter(String url, String un) {

		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.findElement(By.id("email")).sendKeys(un);

		driver.quit();

	}
}
