package TESTNGSCRIPTS;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ThreadpoolSize {

    @Test(invocationCount = 5, threadPoolSize = 10)
    public void register() throws InterruptedException {

        System.out.println("Register");

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com");

        Thread.sleep(2000);
        driver.quit();
    }
}
