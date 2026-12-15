package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

public class LogoutTest extends BaseClass {

    @Test(groups = {"smoke", "regression"})
    public void logoutTest() {
        LoginPage login = new LoginPage(driver);
        login.login(ConfigReader.get("username"), ConfigReader.get("password"));
        login.logout();
        Assert.assertTrue(login.getMessage().contains("You logged out of the secure area!"));
        Assert.assertTrue(login.isLoginPageDisplayed());
    }

    @Test(groups = {"regression"})
    public void directAccessWithoutLoginTest() {
        driver.get(ConfigReader.get("url") + "secure");
        LoginPage login = new LoginPage(driver);
        Assert.assertTrue(login.getMessage().contains("You must login to view the secure area!"));
    }
}
