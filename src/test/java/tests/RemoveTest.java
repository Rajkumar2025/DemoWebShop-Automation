package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.RemovePage;
import pages.UpdatePage;

public class RemoveTest extends BaseTest{

        @Test
        public void Remove() {

            RemovePage removePage = new RemovePage(driver);
            LoginPage loginPage = new LoginPage(driver);
            loginPage.loginbtn();
            loginPage.email("itsrajamailbox@gmail.com");
            loginPage.password("Helloworld");
            loginPage.clickbtn();
            removePage.Updcart();
            removePage.remove();
            removePage.update();


        }
}
