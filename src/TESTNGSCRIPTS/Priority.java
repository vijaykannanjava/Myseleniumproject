package TESTNGSCRIPTS;

import org.testng.annotations.Test;

public class Priority {
	@Test(priority = 1)
	public void login()throws InterruptedException {
		System.out.println("login");
	}
	@Test(priority = 0)
	public void register()throws InterruptedException {
		System.out.println("Register");
	}
	@Test(priority = 2)
	public void Delete()throws InterruptedException {
		System.out.println("Delete");
	}
}


