package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
    WebDriver driver;

    By email = By.id("Email");
    By password = By.id("Password");
    By loginbutton = By.cssSelector("input.login-button");

    public LoginPage(WebDriver driver){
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
}
