package iframes;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Robotclass2{

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demowebshop.tricentis.com/register");

		// STEP 1 → Click Name field to give focus
		driver.findElement(By.id("gender-male")).click();

		driver.findElement(By.id("FirstName")).click();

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

		driver.findElement(By.id("LastName")).click();
		r.keyPress(KeyEvent.VK_K);
		r.keyRelease(KeyEvent.VK_K);

		r.keyPress(KeyEvent.VK_U);
		r.keyRelease(KeyEvent.VK_U);

		r.keyPress(KeyEvent.VK_M);
		r.keyRelease(KeyEvent.VK_M);

		r.keyPress(KeyEvent.VK_A);
		r.keyRelease(KeyEvent.VK_A);

		r.keyPress(KeyEvent.VK_R);
		r.keyRelease(KeyEvent.VK_R);

		// SPACE
		r.keyPress(KeyEvent.VK_SPACE);
		r.keyRelease(KeyEvent.VK_SPACE);

		r.keyPress(KeyEvent.VK_K);
		r.keyRelease(KeyEvent.VK_K);
		
		driver.findElement(By.id("Email")).click();
		// vijay
	    r.keyPress(KeyEvent.VK_V); r.keyRelease(KeyEvent.VK_V);
	    r.keyPress(KeyEvent.VK_I); r.keyRelease(KeyEvent.VK_I);
	    r.keyPress(KeyEvent.VK_J); r.keyRelease(KeyEvent.VK_J);
	    r.keyPress(KeyEvent.VK_A); r.keyRelease(KeyEvent.VK_A);
	    r.keyPress(KeyEvent.VK_Y); r.keyRelease(KeyEvent.VK_Y);

	    // kannan
	    r.keyPress(KeyEvent.VK_K); r.keyRelease(KeyEvent.VK_K);
	    r.keyPress(KeyEvent.VK_A); r.keyRelease(KeyEvent.VK_A);
	    r.keyPress(KeyEvent.VK_N); r.keyRelease(KeyEvent.VK_N);
	    r.keyPress(KeyEvent.VK_N); r.keyRelease(KeyEvent.VK_N);
	    r.keyPress(KeyEvent.VK_A); r.keyRelease(KeyEvent.VK_A);
	    r.keyPress(KeyEvent.VK_N); r.keyRelease(KeyEvent.VK_N);

	    // 580
	    r.keyPress(KeyEvent.VK_5); r.keyRelease(KeyEvent.VK_5);
	    r.keyPress(KeyEvent.VK_8); r.keyRelease(KeyEvent.VK_8);
	    r.keyPress(KeyEvent.VK_0); r.keyRelease(KeyEvent.VK_0);

	    // @  → SHIFT + 2
	    r.keyPress(KeyEvent.VK_SHIFT);
	    r.keyPress(KeyEvent.VK_2);
	    r.keyRelease(KeyEvent.VK_2);
	    r.keyRelease(KeyEvent.VK_SHIFT);

	    // gmail
	    r.keyPress(KeyEvent.VK_G); r.keyRelease(KeyEvent.VK_G);
	    r.keyPress(KeyEvent.VK_M); r.keyRelease(KeyEvent.VK_M);
	    r.keyPress(KeyEvent.VK_A); r.keyRelease(KeyEvent.VK_A);
	    r.keyPress(KeyEvent.VK_I); r.keyRelease(KeyEvent.VK_I);
	    r.keyPress(KeyEvent.VK_L); r.keyRelease(KeyEvent.VK_L);

	    // .
	    r.keyPress(KeyEvent.VK_PERIOD);
	    r.keyRelease(KeyEvent.VK_PERIOD);

	    // com
	    r.keyPress(KeyEvent.VK_C); r.keyRelease(KeyEvent.VK_C);
	    r.keyPress(KeyEvent.VK_O); r.keyRelease(KeyEvent.VK_O);
	    r.keyPress(KeyEvent.VK_M); r.keyRelease(KeyEvent.VK_M);

	    
	    
	    driver.findElement(By.id("Password")).click();
	    
	    r.keyPress(KeyEvent.VK_8);
	    r.keyRelease(KeyEvent.VK_8);

	    r.keyPress(KeyEvent.VK_6);
	    r.keyRelease(KeyEvent.VK_6);

	    r.keyPress(KeyEvent.VK_1);
	    r.keyRelease(KeyEvent.VK_1);

	    r.keyPress(KeyEvent.VK_0);
	    r.keyRelease(KeyEvent.VK_0);

	    r.keyPress(KeyEvent.VK_2);
	    r.keyRelease(KeyEvent.VK_2);

	    r.keyPress(KeyEvent.VK_7);
	    r.keyRelease(KeyEvent.VK_7);

	    r.keyPress(KeyEvent.VK_3);
	    r.keyRelease(KeyEvent.VK_3);

	    r.keyPress(KeyEvent.VK_8);
	    r.keyRelease(KeyEvent.VK_8);

	    r.keyPress(KeyEvent.VK_6);
	    r.keyRelease(KeyEvent.VK_6);

	    r.keyPress(KeyEvent.VK_7);
	    r.keyRelease(KeyEvent.VK_7);
	    
	    

	    driver.findElement(By.id("ConfirmPassword")).click();
	    
	    r.keyPress(KeyEvent.VK_8);
	    r.keyRelease(KeyEvent.VK_8);

	    r.keyPress(KeyEvent.VK_6);
	    r.keyRelease(KeyEvent.VK_6);

	    r.keyPress(KeyEvent.VK_1);
	    r.keyRelease(KeyEvent.VK_1);

	    r.keyPress(KeyEvent.VK_0);
	    r.keyRelease(KeyEvent.VK_0);

	    r.keyPress(KeyEvent.VK_2);
	    r.keyRelease(KeyEvent.VK_2);

	    r.keyPress(KeyEvent.VK_7);
	    r.keyRelease(KeyEvent.VK_7);

	    r.keyPress(KeyEvent.VK_3);
	    r.keyRelease(KeyEvent.VK_3);

	    r.keyPress(KeyEvent.VK_8);
	    r.keyRelease(KeyEvent.VK_8);

	    r.keyPress(KeyEvent.VK_6);
	    r.keyRelease(KeyEvent.VK_6);

	    r.keyPress(KeyEvent.VK_7);
	    r.keyRelease(KeyEvent.VK_7);
	    
	    driver.findElement(By.id("register-button")).click();
	    
		Thread.sleep(5000);
		driver.quit();
	}
}
