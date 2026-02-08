package TESTNGSCRIPTS;

import org.testng.annotations.Test;

public class groups {

    @Test(groups = "smoke")
    public void login() throws InterruptedException {
        System.out.println("Login");
    }

    @Test(groups = "system")
    public void register() throws InterruptedException {
        System.out.println("Register");
    }

    @Test(groups = "smoke")
    public void delete() throws InterruptedException {
        System.out.println("Delete");
    }

    @Test(groups = "system")
    public void update() throws InterruptedException {
        System.out.println("Update");
    }
}
