package iframes;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Popups3 {
	 public static void main(String[] args) throws InterruptedException {

	        // 1. Setup WebDriver
	        // Note: The ChromeDriver executable must be accessible (e.g., in your PATH
	        // or managed by a tool like WebDriverManager)
	        WebDriver driver = new ChromeDriver();
	        
	        // 2. Configure Driver Settings
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        
	        // 3. Navigate to the URL
	        driver.get("https://www.ilovepdf.com/pdf_to_word");
	        
	        // 4. Handle the File Path
	        // The path is relative to your project's root directory.
	        // Make sure you have a directory named 'data' with 'Exceptions.pdf' inside it.
	        File file = new File("./data/Exceptions.pdf");
	        String path = file.getAbsolutePath();
	        System.out.println("Absolute path of the file to upload: " + path);
	        
	        // 5. Upload the File
	        // Selenium performs the upload by sending the absolute file path 
	        // to the hidden HTML input element with type='file'.
	        driver.findElement(By.xpath("//input[@type='file']")).sendKeys(path);
	        
	        // 6. Wait and Close
	        // A hard wait to observe the successful file selection/upload before closing.
	        Thread.sleep(3000); 
	        driver.quit();
	    }
	}
	


