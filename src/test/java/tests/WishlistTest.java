package tests;

import base.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.WishlistPage;

public class WishlistTest extends BaseTest {
    @Test
    public void wish(){
        WishlistPage wiselist = new WishlistPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginbtn();
        loginPage.email("itsrajamailbox@gmail.com");
        loginPage.password("Helloworld");
        loginPage.clickbtn();
        wiselist.cart1();
        wiselist.cart2();
        wiselist.cart3();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,400);");
        wiselist.cart4();
        wiselist.wish();
        wiselist.move();
        wiselist.cart();
    }


}
