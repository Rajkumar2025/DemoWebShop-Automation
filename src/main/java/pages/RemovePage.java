package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RemovePage {
    WebDriver driver;
    By checkbox = By.xpath("/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/form/table/tbody/tr/td[1]/input");
    By email = By.id("Email");
    By password = By.id("Password");
    By loginbutton = By.cssSelector("input.login-button");
    By computingProduct = By.xpath("//img[@alt='Picture of Computing and Internet']");

    public RemovePage(WebDriver driver) {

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
    public void Updcart(){
        driver.findElement(By.xpath("//*[@id=\"topcartlink\"]/a/span[1]")).click();
    }
    public void remove(){
        driver.findElement(checkbox).click();
    }
    public void update(){
        driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/form/div[1]/div/input[1]")).click();
    }
    public void compPro(){
        driver.findElement(computingProduct).click();
    }
}
