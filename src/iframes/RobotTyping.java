package iframes;
import java.awt.AWTException;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RobotTyping {

    public static void main(String[] args) throws AWTException, InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demoapps.qspiders.com/ui/formValidation?sublist=0");

        // STEP 1 → Click Name field to give focus
        driver.findElement(By.id("fullName")).click();

        // STEP 2 → Robot starts typing
        Robot r = new Robot();
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_V);

        r.keyPress(KeyEvent.VK_I);
        r.keyRelease(KeyEvent.VK_I);

        r.keyPress(KeyEvent.VK_J);
        r.keyRelease(KeyEvent.VK_J);

        r.keyPress(KeyEvent.VK_A);
        r.keyRelease(KeyEvent.VK_A);

        r.keyPress(KeyEvent.VK_Y);
        r.keyRelease(KeyEvent.VK_Y);

        Thread.sleep(2000);

        // Click Email field
        driver.findElement(By.id("password")).click();

        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_V);
        r.keyPress(KeyEvent.VK_I);
        r.keyRelease(KeyEvent.VK_I);
        r.keyPress(KeyEvent.VK_J);
        r.keyRelease(KeyEvent.VK_J);
        r.keyPress(KeyEvent.VK_A);
        r.keyRelease(KeyEvent.VK_A);
        r.keyPress(KeyEvent.VK_Y);
        r.keyRelease(KeyEvent.VK_Y);
        
        
     // Click the dropdown first to bring focus
        driver.findElement(By.id("city")).click();
        Thread.sleep(500);

        // Create Robot object
        Robot rb = new Robot();

        // Press DOWN key 3 times to reach "Chennai"
        rb.keyPress(KeyEvent.VK_DOWN);
        rb.keyRelease(KeyEvent.VK_DOWN);
        Thread.sleep(300);

        rb.keyPress(KeyEvent.VK_DOWN);
        rb.keyRelease(KeyEvent.VK_DOWN);
        Thread.sleep(300);

        rb.keyPress(KeyEvent.VK_DOWN);
        rb.keyRelease(KeyEvent.VK_DOWN);
        Thread.sleep(300);

        // Press ENTER to select Chennai
        rb.keyPress(KeyEvent.VK_ENTER);
        rb.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(500);
      
     // Click skills list box
        driver.findElement(By.xpath("//select[contains(@class,'multiple')]")).click();
        Thread.sleep(500);

        

        // Select css 
        rb.keyPress(KeyEvent.VK_SPACE);
        rb.keyRelease(KeyEvent.VK_SPACE);
        Thread.sleep(300);
        
     // CLICK the email field first
        driver.findElement(By.id("//input[@id='emailId']")).click();

        // ---- Robot typing function ----
        


        

        Thread.sleep(5000);

        driver.quit();
}

}