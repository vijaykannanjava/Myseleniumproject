package Basics;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Example2 {
	
	    public static void main(String[] args) throws InterruptedException {

	        // Launch Browser
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

	        // Load the HTML file
	        driver.get("file:///C:/Users/Admin/Downloads/MultipleSelect.html");

	        // Identify dropdown
	        WebElement car = driver.findElement(By.id("cars"));
	        Select sel = new Select(car);

	        // Select options
	        sel.selectByIndex(3);
	        Thread.sleep(500);

	        sel.selectByVisibleText("Volvo");
	        Thread.sleep(500);

	        sel.selectByValue("bmw");
	        Thread.sleep(500);

	        // Check if multi-select
	        System.out.println(sel.isMultiple());
	        System.out.println();

	        // First selected option
	        System.out.println(sel.getFirstSelectedOption().getText());
	        System.out.println();

	        // Get all selected options
	        List<WebElement> all = sel.getAllSelectedOptions();
	        for (WebElement webElement : all) {
	            System.out.println(webElement.getText());
	        }
	        System.out.println();

	        // Get all options
	        List<WebElement> options = sel.getOptions();
	        for (WebElement webElement : options) {
	            System.out.println(webElement.getText());
	        }

	        // Close browser
	        driver.quit();
	    }
	}


