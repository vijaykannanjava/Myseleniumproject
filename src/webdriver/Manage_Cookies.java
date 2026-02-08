package webdriver;

import java.util.Set;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_Cookies {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.netflix.com");

        Thread.sleep(2000);

        // Create a new cookie
        Cookie newCookie = new Cookie("Qspiders", "Selenium_M13");

        // Add the cookie
         driver.manage().addCookie(newCookie);

        // Get all cookies
        Set<Cookie> cookies = driver.manage().getCookies();

        // Print all cookies
        for (Cookie c : cookies) {
            System.out.println(c.getName() + " : " + c.getValue());
        }

        // Get a cookie by name
        System.out.println("Specific Cookie: " + 
            driver.manage().getCookieNamed("Qspiders"));

        // Delete specific cookie
        driver.manage().deleteCookieNamed("Qspiders");

        // Delete all cookies
        driver.manage().deleteAllCookies();

        driver.quit();
    }
}