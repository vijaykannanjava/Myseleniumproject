package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Id {
    public static void main(String[] args) throws InterruptedException {

        
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.AMAZON.com");
   
    
      Thread.sleep(10000);
        driver.findElement(By.partialLinkText("Your Accoun")).click();
        driver.get("https://flipkart.com");
        Thread.sleep(5000);
        driver.findElement(By.partialLinkText("Login")).click();
        driver.findElement(By.partialLinkText("_1wGnMD rX1XT4 _2nD2xJ")).click();
             
        

        Thread.sleep(3000);
        driver.quit();
    }
}


