package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Cookie;




public class Ids {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.hotstar.com");//get();
	
	
	String title=driver.getTitle();//gettitle();
    System.out.println(title);
    
    String CurrentUrl=driver.getCurrentUrl();//getCurrentUrl();
    System.out.println(CurrentUrl);
    
    String PageSource= driver.getPageSource();//getPageSource();
    System.out.println(PageSource);
    
  
   Dimension size=driver.manage().window().getSize();//GETSIZE
   System.out.println(size);
   driver.manage().window().setSize(new Dimension(450,600));//SETSIZE
   
   Point p=driver.manage().window().getPosition();//getposition
   System.out.println(p);
   driver.manage().window().setPosition(new Point(100,150));
   
    
    Thread.sleep(2000);
    //windows handling
    driver.manage().window().minimize();
    Thread.sleep(1000);
	driver.manage().window().maximize();
	 Thread.sleep(5000);
	driver.manage().window().fullscreen();
	 Thread.sleep(3000);
    driver.close();//close();
    driver.quit();//quit()
    
    WebDriver driver1=new FirefoxDriver();//downcasting firefox browser
    driver1.get("http://www.amazon.com");//get()
    
    Thread.sleep(3000);
    Cookie newcookie =new Cookie("QSP","SELENIUM");  
    driver1.manage().addCookie(newcookie);
    Thread.sleep(2000);
    driver1.quit();
  
	
}




}

