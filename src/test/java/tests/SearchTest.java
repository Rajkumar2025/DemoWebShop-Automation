package tests;

import base.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import pages.SearchPage;

public class SearchTest extends BaseTest {
    @Test
    public void search(){
        SearchPage searchPage = new SearchPage(driver);
        searchPage.search();
        searchPage.name("Computing and internet");
        searchPage.clickSearch();
        searchPage.search();
        searchPage.comp();
        searchPage.clicked();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,300);");
        searchPage.addcart();


    }
}
