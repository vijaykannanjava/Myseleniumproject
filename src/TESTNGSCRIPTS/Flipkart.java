package TESTNGSCRIPTS;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Flipkart {

    @Test
    public void flipkart() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com");

        System.out.println(driver.getTitle());

        driver.findElement(By.id("dsc")).click();

        Thread.sleep(2000);

        driver.quit();
    }
}