package iframes;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class Authentication {
	  public static void main(String[] args) throws InterruptedException {

	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://basic-auth-git-main-shashis-projects-4fa03ca5.vercel.app/");

	        Thread.sleep(5000);
	        driver.quit();
	    }
	}
	


