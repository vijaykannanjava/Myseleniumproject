package TESTNGSCRIPTS;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class report {
	@Test
	public void demo() {
		System.out.println("Hello");
		Reporter.log("sql");
		Reporter.log("java", false);
		Reporter.log("api", true);
	}
}
