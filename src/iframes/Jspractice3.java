package iframes;



import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.lang.invoke.StringConcatFactory;
import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Jspractice3{

	public static void main(String[] args) throws InterruptedException, IOException, AWTException {

		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");

		String flipkartId = driver.getWindowHandle();

		Thread.sleep(1000);
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_CONTROL);

		Thread.sleep(1000);
		Set<String> ids = driver.getWindowHandles();
		ids.remove(flipkartId);
		for (String string : ids) {
			driver.switchTo().window(string);
			driver.get("https://www.amazon.com");
		}

		String amazonId = driver.getWindowHandle();

		Thread.sleep(1000);
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_N);
		r.keyRelease(KeyEvent.VK_CONTROL);

		Thread.sleep(1000);
		Set<String> ids1 = driver.getWindowHandles();
		ids1.remove(flipkartId);
		ids1.remove(amazonId);
		for (String string : ids1) {
			driver.switchTo().window(string);
			driver.get("https://www.ajio.com");
		}

		Thread.sleep(1000);
		Set<String> ids2 = driver.getWindowHandles();
		for (String string : ids2) {
			driver.switchTo().window(string);
			String title = driver.getTitle();
			if (title.contains("Amazon")) {
				Thread.sleep(5000);
				driver.close();
			}
				
		}

	}

}
	


