package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page object for the "Update quantity in cart" flow on DemoWebShop.
 *
 * NOTE: the bogus import `org.bouncycastle.cms.RecipientId.password` has
 * been removed - it was a static field from BouncyCastle that collided
 * with the `password` By-locator declared in this class and had nothing
 * to do with Selenium or login.
 */
public class UpdatePage extends BaseTest {

    WebDriver driver;
    WebDriverWait wait;

    By email = By.id("Email");
    By password = By.id("Password");
    By loginbutton = By.cssSelector("input.login-button");

    By computingProduct = By.xpath("/html/body/div[4]/div[1]/div[2]/ul[1]/li[2]/a");
    By lap = By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[1]/div[2]/div/div/a/img");
    By lap2 = By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[3]/div/div/div[1]/a/img");

    // AJAX success notification shown by AjaxCart.addproducttocart_details()
    By addToCartSuccessBar = By.cssSelector("#bar-notification.success");

    public UpdatePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void Updcart() {
        wait.until(ExpectedConditions.elementToBeClickable(By.className("ico-login"))).click();
    }

    public void email(String emailAddress) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(emailAddress);
    }

    public void password(String passwordValue) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(passwordValue);
    }

    public void clickbtn() {
        wait.until(ExpectedConditions.elementToBeClickable(loginbutton)).click();
    }

    public void shopcart() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"topcartlink\"]/a/span[1]"))).click();
    }

    public void qntchn() {
        WebElement qty = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"addtocart_31_EnteredQuantity\"]"))
        );
        qty.clear();
        qty.sendKeys("2");
    }

    /**
     * Clicks "Add to cart" on a PRODUCT PAGE (e.g. after com() -> com1() ->
     * com2() -> qntchn() has navigated to a specific product and set its
     * quantity). This is the AJAX button discussed earlier - it fires
     * AjaxCart.addproducttocart_details() and does not reload the page,
     * so we wait for the success notification bar instead of a page load.
     *
     * This replaces the old clickcart() which reused a cart-page xpath
     * on the wrong page and timed out.
     */
    public void addToCartOnProductPage(String productId) {
        By addToCartBtn = By.cssSelector("input[data-productid='" + productId + "']");
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartSuccessBar));
    }

    /**
     * Checks the "Remove" checkbox next to a line item ON THE SHOPPING
     * CART PAGE. nopCommerce uses checkbox inputs named
     * "removefromcart{id}" per row rather than a standalone remove button -
     * checking it and then calling updateCart() is what actually removes
     * the item.
     */
    public void remove() {
        By removeCheckbox = By.cssSelector("input[name^='removefromcart']");
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(removeCheckbox));
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    /**
     * Clicks "Update shopping cart" ON THE SHOPPING CART PAGE. This both
     * applies quantity changes made in the cart's own qty fields AND
     * processes any checked "Remove" checkboxes. Located by nopCommerce's
     * stable name="updatecart" attribute rather than a brittle absolute
     * xpath.
     */
    public void updateCart() {
        By updateCartBtn = By.cssSelector("input[name='updatecart']");
        wait.until(ExpectedConditions.elementToBeClickable(updateCartBtn)).click();
    }

    public void com() {
        wait.until(ExpectedConditions.elementToBeClickable(computingProduct)).click();
    }

    public void com1() {
        wait.until(ExpectedConditions.elementToBeClickable(lap)).click();
    }

    public void com2() {
        wait.until(ExpectedConditions.elementToBeClickable(lap2)).click();
    }

    /**
     * Generic AJAX-safe "Add to cart" click, usable for any product page.
     * Locates the button by its data-productid attribute (stable across
     * products) and waits for the AJAX success notification to appear
     * before returning, instead of racing ahead of the async request.
     *
     * Example: addToCart("31") for the 14.1-inch Laptop.
     */
    public void addToCart(String productId) {
        By addToCartBtn = By.cssSelector("input[data-productid='" + productId + "']");
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartSuccessBar));
    }
}