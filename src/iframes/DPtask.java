package iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DPtask {
    public static void main(String[] args) {

    	 WebDriver driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

         driver.get("https://jqueryui.com/datepicker/");
         driver.switchTo().frame(0);

         // ---- Target Date ----
         String targetMonth = "March";
         String targetYear = "1996";
         String targetDay = "8";

         driver.findElement(By.id("datepicker")).click();

         while (true) {

             String currentMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
             String currentYear = driver.findElement(By.className("ui-datepicker-year")).getText();

             if (currentMonth.equals(targetMonth) && currentYear.equals(targetYear)) {
                 driver.findElement(By.xpath("//a[text()='" + targetDay + "']")).click();
                 break;
             }

             // If target year is past → click Prev
             if (Integer.parseInt(currentYear) > Integer.parseInt(targetYear)) {
                 driver.findElement(By.xpath("//a[@title='Prev']")).click();
             }
             // If target year is future → click Next
             else {
                 driver.findElement(By.xpath("//a[@title='Next']")).click();
             }
         }

         driver.quit();
     }
 }