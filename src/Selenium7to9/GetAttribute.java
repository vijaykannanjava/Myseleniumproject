package Selenium7to9;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");

		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		// using for loop
		for (int i = 0; i < links.size(); i++) {

			String url = links.get(i).getAttribute("href");

			// String attribute1 = e1.get(i).getDomProperty("href");

			// String attribute2 = e1.get(i).getDomAttribute("href");
			System.out.println(url);
		}
		Thread.sleep(3000);
		driver.quit();
	}

}
