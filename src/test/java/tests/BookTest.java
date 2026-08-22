package tests;

import base.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import pages.BookPage;
import pages.LoginPage;

public class BookTest extends BaseTest {

    @Test
    public void Validbook() {

        BookPage bookpage = new BookPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // =========================
        // LOGIN
        // =========================

        loginPage.loginbtn();
        loginPage.email("itsrajamailbox@gmail.com");
        loginPage.password("Helloworld");
        loginPage.clickbtn();

        // =========================
        // SEARCH BOOK
        // =========================

        bookpage.search();
        bookpage.name("computing and internet");
        bookpage.clickSearch();

        // =========================
        // SELECT BOOK
        // =========================

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,400);");
        bookpage.clickk();

        // =========================
        // QUANTITY
        // =========================

        bookpage.enterQuantity("2");

        // =========================
        // ADD TO CART
        // =========================

        bookpage.addCart1();

        // =========================
        // BACK
        // =========================

        driver.navigate().back();
        js.executeScript("window.scrollBy(0,-300);");

        // =========================
        // COMPUTER CATEGORY
        // =========================

        bookpage.comp();
        bookpage.comp1();
        js.executeScript("window.scrollBy(0,300);");
        bookpage.compord();
        js.executeScript("window.scrollBy(0,-300);");

        // =========================
        // CART
        // =========================

        bookpage.shop();
        bookpage.check();
        bookpage.cart();

        // =========================
        // BILLING ADDRESS
        // =========================

        bookpage.cont();

        // =========================
        // SHIPPING ADDRESS
        // =========================

        js.executeScript("window.scrollBy(0,400);");
        bookpage.add1();

        // =========================
        // PICKUP
        // =========================

        bookpage.check1();

        // =========================
        // SHIPPING ADDRESS CONTINUE
        // =========================

        bookpage.cont2();

        // =========================
        // SHIPPING METHOD
        // =========================

        bookpage.cont3();

        // =========================
        // PAYMENT METHOD
        // =========================

        bookpage.selectCashOnDelivery();
        bookpage.cont5();

        // =========================
        // PAYMENT INFORMATION
        // =========================

        bookpage.cont6();

        // =========================
        // CONFIRM ORDER
        // =========================

        js.executeScript("window.scrollBy(0,600);");
        bookpage.cont7();
    }
}