package Tekpyramidtask1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class demoappspractice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/slider?sublist=0");

		Actions act= new Actions(driver);


		//WebElement e1 = driver.findElement(By.xpath("//button[text()='Right Click']"));
		//act.contextClick(e1).perform();
		// Thread.sleep(1000);
		//WebElement e2 = driver.findElement(By.id("btn_a"));
		//act.doubleClick(e2).perform();
		
		WebElement e1 = driver.findElement(By.id("slide"));
		act.dragAndDropBy(e1, 50, 0).perform();
        



	}

}
