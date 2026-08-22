package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginbtn();
        loginPage.email("itsrajamailbox@gmail.com");
        loginPage.password("Helloworld");
        loginPage.clickbtn();

        Assert.assertTrue(driver.findElement(By.className("ico-logout")).isDisplayed());

    }


}
