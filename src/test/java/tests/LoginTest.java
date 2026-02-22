package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DriverManager;

public class LoginTest extends BaseTest {

    @Test(retryAnalyzer = utils.RetryAnalyzer.class)
    public void validLoginTest() {

        LoginPage login = new LoginPage(DriverManager.getDriver());
        login.login("standard_user", "secret_sauce");
    }
}