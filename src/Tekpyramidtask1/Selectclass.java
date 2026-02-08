package Tekpyramidtask1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Selectclass {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://techcanvass.com/Examples/multi-select.html?srsltid=AfmBOoq9XvWP7ZWFTaqWc-3fSJfaK0-wXTPxr4eiXdyGkzRRrpbNo6rZ");
	
	Select sel = new Select(driver.findElement(By.id("multiselect"))); // example id
	System.out.println(sel.isMultiple()); // should return true
	
	WebElement cars = driver.findElement(By.id("multiselect"));
	Select sel1 = new Select(cars);

	sel1.selectByVisibleText("Volvo");
	sel1.selectByVisibleText("Audi");
	sel1.selectByVisibleText("Honda");

	List<WebElement> selected = sel.getAllSelectedOptions();

	for (WebElement option : selected) {
	    System.out.println(option.getText());
	}


	
}

}
