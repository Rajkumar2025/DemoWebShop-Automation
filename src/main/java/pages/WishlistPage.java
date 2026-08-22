package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WishlistPage extends BaseTest {
    WebDriver driver;
    By checkbox = By.xpath("/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/form/table/tbody/tr/td[1]/input");
    By email = By.id("Email");
    By password = By.id("Password");
    By loginbutton = By.cssSelector("input.login-button");
    By wishlist = By.xpath("/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[4]/a/span[1]");
    By movecart = By.xpath("/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div[1]/form/table/tbody/tr/td[2]/input")  ;
    By addcart = By.xpath("/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div[1]/form/div/div/input[2]");
    By smartphone = By.xpath("/html/body/div[4]/div[1]/div[2]/ul[1]/li[3]/a");
    By phone = By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[1]/div[2]/div/div/a/img");
    By phone1 = By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[3]/div[1]/div/div[1]/a/img");
    By wish = By.xpath("//*[@id=\"add-to-wishlist-button-43\"]");
    public WishlistPage(WebDriver driver){
        this.driver = driver;
    }
    public void loginbtn(){
        driver.findElement(By.className("ico-login")).click();
    }

    public void email(String emailAddress){
        driver.findElement(email).sendKeys(emailAddress);
    }
    public void password(String passwordValue){
        driver.findElement(password).sendKeys(passwordValue);
    }
    public void clickbtn(){
        driver.findElement(loginbutton).click();
    }
    public void wish(){
        driver.findElement(wishlist).click();
    }
    public void move(){
        driver.findElement(movecart).click();
    }
    public void cart(){
        driver.findElement(addcart).click();
    }
    public void cart1(){
        driver.findElement(smartphone).click();
    }
    public void cart2(){
        driver.findElement(phone).click();
    }

    public void cart3(){
        driver.findElement(phone1).click();
    }
    public void cart4(){
        driver.findElement(wish).click();
    }


}
