package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByIndAndDep {
	public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");

        driver.findElement(By.name("q")).sendKeys("iphone" + Keys.ENTER);

        String price = driver.findElement(
                By.xpath("(//div[@class='kzDlHZ'])[1]/../../div[2]/div[1]/div/div"))
                .getText();

        System.out.println(price);

        Thread.sleep(3000);
        driver.quit();
    }
}

