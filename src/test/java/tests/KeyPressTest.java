package tests;

import base.BaseClass;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.WaitUtils;

/** 26 runs: one for each letter A to Z. */
public class KeyPressTest extends BaseClass {

    @DataProvider(name = "letters")
    public Object[][] letters() {
        Object[][] data = new Object[26][1];
        for (int i = 0; i < 26; i++) {
            data[i][0] = String.valueOf((char) ('A' + i));
        }
        return data;
    }

    @Test(dataProvider = "letters", groups = {"regression"})
    public void keyPressTest(String letter) {
        driver.get(ConfigReader.get("url") + "key_presses");
        WaitUtils wait = new WaitUtils(driver);
        wait.visible(By.id("target")).sendKeys(letter.toLowerCase());
        Assert.assertEquals(wait.visible(By.id("result")).getText(), "You entered: " + letter);
    }
}
