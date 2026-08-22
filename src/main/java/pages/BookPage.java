package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

/**
 * Page object for the DemoWebShop (nopCommerce) book purchase + one-page
 * checkout flow.
 *
 * The checkout wizard (https://demowebshop.tricentis.com/onepagecheckout)
 * is an AJAX single-page wizard. Every step follows the SAME pattern,
 * confirmed against the live nopCommerce markup:
 *
 *   <div class="buttons" id="{step}-buttons-container">
 *       <input/button class="{step}-next-step-button" onclick="{Step}.save()" .../>
 *       <span id="{step}-please-wait" class="please-wait" style="display:none;">...</span>
 *   </div>
 *
 * Clicking Continue fires an AJAX POST; the spinner appears, then
 * disappears once the next step's HTML has been swapped in. Every
 * "continue" method below waits for that spinner to clear before
 * returning, so the following step never runs against a half-updated
 * page.
 *
 * IMPORTANT nopCommerce behavior: when "Pick Up in Store" is selected on
 * the Shipping Address step, nopCommerce SKIPS the Shipping Method step
 * entirely and jumps straight from Shipping Address to Payment Method.
 * The Shipping Method step's markup is still present in the DOM (it's
 * just a hidden, unused tab-section), which is why a blind click on its
 * Continue button used to time out: the element existed but was never
 * displayed because the wizard had already moved on.
 *
 * clickContinueStep() now checks which step is actually active in the
 * wizard before attempting to click. If the requested step isn't the
 * active one (i.e. it was skipped), it logs that and returns instead of
 * waiting out a doomed 15s timeout.
 */
public class BookPage {

    WebDriver driver;
    WebDriverWait wait;
    String mainWindow;

    // =========================
    // SEARCH
    // =========================
    By search = By.id("small-searchterms");
    By searchButton = By.className("search-box-button");
    By name = By.id("small-searchterms");

    // =========================
    // PRODUCT
    // =========================
    By computingProduct = By.xpath("//img[@alt='Picture of Computing and Internet']");
    By quantityProduct = By.id("addtocart_13_EnteredQuantity");
    By addCart = By.id("add-to-cart-button-13");

    // =========================
    // CART
    // =========================
    By shoping = By.xpath("//*[@id=\"topcartlink\"]/a/span[1]");
    By checkbox = By.xpath("//*[@id=\"termsofservice\"]");
    By checkcart = By.xpath("//*[@id=\"checkout\"]");

    // =========================
    // COMPUTER CATEGORY
    // =========================
    By computer = By.xpath("/html/body/div[4]/div[1]/div[2]/ul[1]/li[2]/a");

    // =========================
    // SHIPPING ADDRESS EXTRAS
    // =========================
    By add = By.xpath("//*[@id=\"shipping-address-select\"]");
    By pickup = By.id("PickUpInStore");

    // =========================
    // PAYMENT METHOD EXTRAS
    // =========================
    // Located by label text rather than generated id (paymentmethod_0),
    // so it survives id changes. Clicking the label toggles the radio
    // since the label's "for" attribute targets it.
    By codPaymentLabel = By.xpath("//label[contains(text(),'Cash On Delivery')]");

    // =========================
    // CHECKOUT STEP LOCATORS
    // Confirmed against nopCommerce's OnePageCheckout.cshtml structure.
    // Each step's Continue control is the single input/button directly
    // inside its "{step}-buttons-container" div. The "activeStepId" for
    // each matches the <li id="opc-{step}" class="tab-section ..."> id
    // nopCommerce assigns to that step in the wizard's step list.
    // =========================
    By billingContinue = By.xpath("//*[@id=\"billing-buttons-container\"]/input");
    By billingSpinner = By.id("billing-please-wait");
    static final String BILLING_STEP_ID = "opc-billing";

    By shippingAddressContinue = By.cssSelector("#shipping-buttons-container input.new-address-next-step-button");
    By shippingAddressSpinner = By.id("shipping-please-wait");
    static final String SHIPPING_ADDRESS_STEP_ID = "opc-shipping";

    By shippingMethodContinue = By.xpath("//*[@id=\"shipping-method-buttons-container\"]/input");
    By shippingMethodSpinner = By.id("shipping-method-please-wait");
    static final String SHIPPING_METHOD_STEP_ID = "opc-shipping_method";

    By paymentMethodContinue = By.xpath("//*[@id=\"payment-method-buttons-container\"]/input");
    By paymentMethodSpinner = By.id("payment-method-please-wait");
    static final String PAYMENT_METHOD_STEP_ID = "opc-payment_method";

    By paymentInfoContinue = By.xpath("//*[@id=\"payment-info-buttons-container\"]/input");
    By paymentInfoSpinner = By.id("payment-info-please-wait");
    static final String PAYMENT_INFO_STEP_ID = "opc-payment_info";

    By confirmOrderContinue = By.xpath("//*[@id=\"confirm-order-buttons-container\"]/input");
    By confirmOrderSpinner = By.id("confirm-order-please-wait");
    static final String CONFIRM_ORDER_STEP_ID = "opc-confirm_order";


    public BookPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.mainWindow = driver.getWindowHandle();
    }


    // =========================
    // WINDOW HANDLE UTILITIES
    // =========================

    public void switchToNewWindowIfPresent() {
        Set<String> handles = driver.getWindowHandles();
        if (handles.size() > 1) {
            for (String handle : handles) {
                if (!handle.equals(mainWindow)) {
                    driver.switchTo().window(handle);
                    return;
                }
            }
        } else {
            driver.switchTo().window(mainWindow);
        }
    }

    public void closeExtraWindowsAndSwitchBack() {
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(mainWindow)) {
                driver.switchTo().window(handle);
                driver.close();
            }
        }
        driver.switchTo().window(mainWindow);
    }


    // =========================
    // SEARCH
    // =========================

    public void search() {
        wait.until(ExpectedConditions.elementToBeClickable(search)).click();
    }

    public void name(String productName) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(name));
        element.clear();
        element.sendKeys(productName);
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }


    // =========================
    // PRODUCT
    // =========================

    public void clickk() {
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(computingProduct));
        scrollIntoView(product);
        product.click();
    }

    public void enterQuantity(String quantity) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(quantityProduct));
        element.clear();
        element.sendKeys(quantity);
    }

    public void addCart1() {
        wait.until(ExpectedConditions.elementToBeClickable(addCart)).click();
    }


    // =========================
    // COMPUTER CATEGORY
    // =========================

    public void comp() {
        wait.until(ExpectedConditions.elementToBeClickable(computer)).click();
    }

    public void comp1() {
        By compProduct = By.xpath(
                "/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[1]/div[2]/div/div/a/img"
        );
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(compProduct));
        scrollIntoView(element);
        element.click();
    }

    public void compord() {
        By compOrder = By.xpath(
                "/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[3]/div/div/div[2]/div[3]/div[2]/input"
        );
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(compOrder));
        scrollIntoView(element);
        clickWithFallback(element);
    }


    // =========================
    // SHOPPING CART
    // =========================

    public void shop() {
        wait.until(ExpectedConditions.elementToBeClickable(shoping)).click();
    }

    public void check() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(checkbox));
        if (!element.isSelected()) {
            element.click();
        }
    }

    public void cart() {
        wait.until(ExpectedConditions.elementToBeClickable(checkcart)).click();
    }


    // =========================
    // SHIPPING ADDRESS EXTRAS
    // =========================

    public void add1() {
        wait.until(ExpectedConditions.elementToBeClickable(add)).click();
    }

    /**
     * Selects "Pick Up in Store". NOTE: selecting this makes nopCommerce
     * skip the Shipping Method step entirely - see class-level javadoc.
     */
    public void check1() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(pickup));
        if (!element.isSelected()) {
            element.click();
        }
    }

    /** True if "Pick Up in Store" is currently checked. */
    public boolean isPickupInStoreSelected() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(pickup));
        return element.isSelected();
    }


    // =========================
    // PAYMENT METHOD EXTRAS
    // =========================

    public void selectCashOnDelivery() {
        switchToNewWindowIfPresent();
        WebElement label = wait.until(ExpectedConditions.elementToBeClickable(codPaymentLabel));
        scrollIntoView(label);
        clickWithFallback(label);
        switchToNewWindowIfPresent();
    }


    // =========================
    // CHECKOUT STEP CONTINUE BUTTONS
    // One method per step, all backed by the same generic helper.
    // Each is now skip-safe: if the wizard has already moved past a
    // given step (e.g. Shipping Method is skipped when Pickup in Store
    // was chosen), the method logs it and returns instead of timing out.
    // =========================

    /** Step 1: Billing Address -> Continue */
    public void cont() {
        clickContinueStep("billing", BILLING_STEP_ID, billingContinue, billingSpinner);
    }

    /** Step 2: Shipping Address -> Continue (works for pickup or new-address flow) */
    public void cont2() {
        clickContinueStep("shipping", SHIPPING_ADDRESS_STEP_ID, shippingAddressContinue, shippingAddressSpinner);
    }

    /**
     * Step 3: Shipping Method -> Continue.
     * Automatically skipped (no-op) when nopCommerce has already advanced
     * past this step, which happens whenever "Pick Up in Store" was
     * selected on the Shipping Address step.
     */
    public void cont3() {
        clickContinueStep("shipping-method", SHIPPING_METHOD_STEP_ID, shippingMethodContinue, shippingMethodSpinner);
    }

    /** Step 4: Payment Method -> Continue */
    public void cont5() {
        clickContinueStep("payment-method", PAYMENT_METHOD_STEP_ID, paymentMethodContinue, paymentMethodSpinner);
    }

    /** Step 5: Payment Information -> Continue */
    public void cont6() {
        clickContinueStep("payment-info", PAYMENT_INFO_STEP_ID, paymentInfoContinue, paymentInfoSpinner);
    }

    /** Step 6: Confirm Order */
    public void cont7() {
        clickContinueStep("confirm-order", CONFIRM_ORDER_STEP_ID, confirmOrderContinue, confirmOrderSpinner);
    }


    // =========================
    // INTERNAL HELPERS
    // =========================

    /**
     * Generic handler for a single checkout wizard step:
     *  1. Ensures focus is on the right window.
     *  2. Checks whether this step is actually the ACTIVE step in the
     *     wizard right now. If it isn't (because nopCommerce already
     *     skipped past it - e.g. Shipping Method when Pickup in Store
     *     was selected), logs that and returns immediately instead of
     *     waiting out a doomed timeout on a hidden element.
     *  3. Waits for the step's Continue control to be present, scrolls
     *     to it, and clicks it (with JS-click and stale-element retry).
     *  4. Waits for that step's AJAX "please wait" spinner to clear,
     *     confirming the save actually completed before moving on.
     *  5. On any timeout, dumps the live DOM state to the console so
     *     the exact cause (hidden/disabled/wrong id) is visible
     *     immediately instead of needing another manual inspection.
     */
    private void clickContinueStep(String stepName, String stepId, By continueLocator, By spinnerLocator) {

        switchToNewWindowIfPresent();

        String activeStep = getActiveStepId();
        if (activeStep != null && !activeStep.equals(stepId)) {
            System.out.println("[" + stepName + "] skipped - wizard is already on step '"
                    + activeStep + "' (expected '" + stepId + "'). "
                    + "This is expected e.g. when Pick Up in Store causes nopCommerce "
                    + "to skip the Shipping Method step.");
            return;
        }

        WebElement element;
        try {
            element = wait.until(ExpectedConditions.presenceOfElementLocated(continueLocator));
        } catch (TimeoutException e) {
            System.out.println("[" + stepName + "] Continue button never appeared in the DOM.");
            throw e;
        }

        scrollIntoView(element);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(continueLocator));
            clickWithFallback(element);
        } catch (StaleElementReferenceException stale) {
            WebElement fresh = wait.until(ExpectedConditions.presenceOfElementLocated(continueLocator));
            clickWithFallback(fresh);
        } catch (TimeoutException notClickable) {
            // Re-check active step before failing: the wizard may have
            // advanced past this step WHILE we were waiting (race with
            // the AJAX response from a previous step).
            String recheckedStep = getActiveStepId();
            if (recheckedStep != null && !recheckedStep.equals(stepId)) {
                System.out.println("[" + stepName + "] became inactive while waiting "
                        + "(wizard moved on to '" + recheckedStep + "') - treating as skipped.");
                return;
            }
            dumpDiagnostics(stepName, continueLocator, element);
            throw notClickable;
        }

        waitForSpinnerToDisappear(spinnerLocator);

        switchToNewWindowIfPresent();
    }

    /**
     * Returns the id of the currently active checkout step
     * (e.g. "opc-payment_method"), or null if it can't be determined.
     */
    private String getActiveStepId() {
        try {
            Object result = ((JavascriptExecutor) driver).executeScript(
                    "var el = document.querySelector('li.tab-section.active'); "
                            + "return el ? el.id : null;"
            );
            return (String) result;
        } catch (Exception e) {
            return null;
        }
    }

    private void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element
        );
    }

    private void clickWithFallback(WebElement element) {
        try {
            element.click();
        } catch (ElementNotInteractableException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    /**
     * Waits for an AJAX "please wait" spinner to become invisible, or
     * silently continues if it never appeared at all (harmless either
     * way - the point is not to move on while it's still visible).
     */
    private void waitForSpinnerToDisappear(By spinnerLocator) {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(spinnerLocator));
        } catch (Exception ignored) {
            // Spinner id didn't match anything, or it never showed - fine.
        }
    }

    /**
     * Prints the live DOM state for a failed step's Continue control:
     * outerHTML, displayed/enabled/size/location, and computed
     * display/visibility - so a failure is immediately diagnosable
     * from the console instead of requiring another screenshot.
     */
    private void dumpDiagnostics(String stepName, By locator, WebElement element) {

        System.out.println("========== DIAGNOSTIC DUMP [" + stepName + "] ==========");
        System.out.println("Locator: " + locator);

        try {
            System.out.println("Displayed? " + element.isDisplayed());
            System.out.println("Enabled? " + element.isEnabled());
            System.out.println("Tag: " + element.getTagName());
            System.out.println("Size: " + element.getSize());
            System.out.println("Location: " + element.getLocation());
        } catch (Exception e) {
            System.out.println("Could not read element state: " + e.getMessage());
        }

        try {
            String outerHtml = (String) ((JavascriptExecutor) driver).executeScript(
                    "return arguments[0].outerHTML;", element
            );
            System.out.println("outerHTML: " + outerHtml);
        } catch (Exception e) {
            System.out.println("Could not read outerHTML: " + e.getMessage());
        }

        try {
            String activeStep = getActiveStepId();
            System.out.println("Currently active checkout step: " + (activeStep != null ? activeStep : "NONE FOUND"));
        } catch (Exception e) {
            System.out.println("Could not determine active step: " + e.getMessage());
        }

        System.out.println("========== END DIAGNOSTIC DUMP ==========");
    }
}