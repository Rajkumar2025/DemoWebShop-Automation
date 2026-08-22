package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.UpdatePage;

public class UpdateTest extends BaseTest {

    @Test
    public void Updpage() {

        UpdatePage updatePage = new UpdatePage(driver);

        // Login
        updatePage.Updcart();
        updatePage.email("itsrajamailbox@gmail.com");
        updatePage.password("Helloworld");
        updatePage.clickbtn();

        // Go to cart (empty at this point), then browse to a product
        updatePage.shopcart();
        updatePage.com();
        updatePage.com1();
        updatePage.com2();

        // On the product page: set quantity, then add to cart (AJAX)
        updatePage.qntchn();
        updatePage.addToCartOnProductPage("31");

        // Back on the shopping cart page: check remove, then submit update
        updatePage.shopcart();
        updatePage.remove();
        updatePage.updateCart();
    }
}