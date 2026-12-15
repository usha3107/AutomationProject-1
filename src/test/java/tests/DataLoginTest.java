package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

/** 40 runs: 20 wrong usernames and 20 wrong passwords. */
public class DataLoginTest extends BaseClass {

    @DataProvider(name = "badUsers")
    public Object[][] badUsers() {
        return rows("TOMSMITH", "Tomsmith", "tomsmit", "tomsmithh", " tomsmith", "tomsmith ", "tom smith",
                "tom.smith", "tom_smith", "tom-smith", "admin", "root", "guest", "test", "user1",
                "12345", "@@@@", "tomsmith@mail.com", "smithtom", "a");
    }

    @DataProvider(name = "badPasswords")
    public Object[][] badPasswords() {
        return rows("supersecretpassword!", "SUPERSECRETPASSWORD!", "SuperSecretPassword",
                "SuperSecretPassword!!", " SuperSecretPassword!", "SuperSecretPassword! ",
                "Super Secret Password!", "SuperSecret", "Password!", "password", "123456", "admin",
                "qwerty", "!!!!", "abc123", "letmein", "SuperSecretPassword?", "superSecretPassword!",
                "tomsmith", "x");
    }

    private Object[][] rows(String... values) {
        Object[][] data = new Object[values.length][1];
        for (int i = 0; i < values.length; i++) {
            data[i][0] = values[i];
        }
        return data;
    }

    @Test(dataProvider = "badUsers", groups = {"regression"})
    public void wrongUsernameTest(String user) {
        LoginPage login = new LoginPage(driver);
        login.login(user, ConfigReader.get("password"));
        Assert.assertTrue(login.getMessage().contains("Your username is invalid!"));
    }

    @Test(dataProvider = "badPasswords", groups = {"regression"})
    public void wrongPasswordTest(String pass) {
        LoginPage login = new LoginPage(driver);
        login.login(ConfigReader.get("username"), pass);
        Assert.assertTrue(login.getMessage().contains("Your password is invalid!"));
    }
}
