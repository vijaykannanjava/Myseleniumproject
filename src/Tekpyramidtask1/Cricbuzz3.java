package Tekpyramidtask1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cricbuzz3 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.cricbuzz.com/");

    driver.findElement(By.xpath("//a[text()='Live Scores']")).click();
    driver.findElement(By.xpath("//a[text()='Schedule']")).click();
    driver.findElement(By.xpath("//a[text()='Archives']")).click();
    driver.findElement(By.xpath("//a[text()='News']")).click();
    driver.findElement(By.xpath("//a[text()='Series']")).click();
    driver.findElement(By.xpath("//a[text()='Teams']")).click();
    driver.findElement(By.xpath("//a[text()='Videos']")).click();
    driver.findElement(By.xpath("//a[text()='Rankings']")).click();
    driver.findElement(By.xpath("//a[text()='More']")).click();
    Thread.sleep(3000);
    driver.quit();
    
}
}
