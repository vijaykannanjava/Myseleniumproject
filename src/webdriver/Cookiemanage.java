package webdriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Cookie;
import java.util.Set;

public class Cookiemanage {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://www.google.com");

        // 1. Get all cookies
        Set<Cookie> cookies = driver.manage().getCookies();
        System.out.println("Total cookies: " + cookies.size());

        // 2. Print all cookies
        for (Cookie c : cookies) {
            System.out.println(c.getName() + " = " + c.getValue());
        }

       
     
        driver.manage().deleteAllCookies();
    }
}
