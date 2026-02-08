package webdriver;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class MultipleElements {
    
    public static void main(String[] args) throws InterruptedException {
        
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com");
        
        List<WebElement> ele = driver.findElements(By.partialLinkText("Create"));
        System.out.println(ele.size());
        
        ele.get(0).click();
        
        Thread.sleep(3000);
        driver.quit();
        
    }
    
}