package webdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.flipkart.com/");
        Thread.sleep(2000);

        driver.navigate().to("https://www.amazon.com/");
        Thread.sleep(2000);

        driver.navigate().back();   // Go back to Flipkart
        Thread.sleep(2000);

        driver.navigate().forward();   // Go forward to Amazon
        Thread.sleep(2000);

        driver.navigate().refresh();   // Refresh Amazon page
        Thread.sleep(3000);

        driver.quit();
    }
}