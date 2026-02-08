package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import java.util.List;

public class T {
    public static void main(String[] args) throws InterruptedException {

         

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com");

        List<WebElement> links = driver.findElements(By.tagName("A"));
        int count = links.size();
        System.out.println("Count = " + count);

        for (int i = 0; i < count; i++) {
            String text = links.get(i).getText();
            System.out.println(text);
        }

        driver.quit();
    }
}