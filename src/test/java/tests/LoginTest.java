package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseClass {

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][] {
            {"tomsmith", "wrong_password", "Your password is invalid!"},
            {"invalid_user", "SuperSecretPassword!", "Your username is invalid!"},
            {"", "SuperSecretPassword!", "Your username is invalid!"},
            {"tomsmith", "", "Your password is invalid!"},
            {"", "", "Your username is invalid!"}
        };
    }

    @Test(groups = {"smoke", "regression"})
    public void validLoginTest() {
        LoginPage login = new LoginPage(driver);
        login.login(ConfigReader.get("username"), ConfigReader.get("password"));
        Assert.assertTrue(login.getMessage().contains("You logged into a secure area!"));
    }

    @Test(dataProvider = "invalidLoginData", groups = {"regression"})
    public void invalidLoginTest(String user, String pass, String expected) {
        LoginPage login = new LoginPage(driver);
        login.login(user, pass);
        Assert.assertTrue(login.getMessage().contains(expected));
    }

    @Test(groups = {"regression"})
    public void loginPageIsDisplayedTest() {
        LoginPage login = new LoginPage(driver);
        login.open();
        Assert.assertTrue(login.isLoginPageDisplayed());
    }
}
