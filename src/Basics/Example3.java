package Basics;
import java.security.SecureRandomParameters;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Example3 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://www.facebook.com");

        driver.findElement(By.linkText("Create new account")).click();

        WebElement day = driver.findElement(By.id("day"));
        Select sel = new Select(day);

        Thread.sleep(1000);
        sel.selectByIndex(23);

        Thread.sleep(1000);
        sel.selectByValue("7");

        Thread.sleep(1000);
        sel.selectByVisibleText("25");

        Thread.sleep(1000);
        sel.selectByContainsVisibleText("1");

        sel.getWrappedElement().click();

        Thread.sleep(1000);
        sel.getWrappedElement().sendKeys("5");

        System.out.println(sel.getWrappedElement().getText());

        Thread.sleep(1000);
        driver.quit();
    }
}