package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage {
    WebDriver driver;

    By search = By.id("small-searchterms");
    By searchButton = By.className("search-box-button");
    By name = By.id("small-searchterms");
    By computer = By.xpath("/html/body/div[4]/div[1]/div[2]/ul[1]/li[2]/a");
    By click = By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[1]/div[2]/div/div/a/img");

    public SearchPage(WebDriver driver) {

        this.driver = driver;
    }
    public void search() {
        driver.findElement(search).click();
    }

    public void name(String Productname) {
        driver.findElement(name).sendKeys(Productname);
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }
    public void comp() {
        driver.findElement(computer).click();
    }

    public void comp1() {
        driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[1]/div[2]/div/div/a/img")).click();
    }
    public void clicked() {
        driver.findElement(click).click();
    }
    public void addcart() {
        driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
    }
}
