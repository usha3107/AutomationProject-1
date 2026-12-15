package tests;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.WaitUtils;

/** 20 runs: typing numbers into the number field. */
public class InputsTest extends BaseClass {

    @DataProvider(name = "numbers")
    public Object[][] numbers() {
        String[] values = {"0", "1", "2", "5", "7", "9", "10", "25", "50", "99", "100", "500",
                "999", "1000", "12345", "-1", "-10", "-100", "2026", "100000"};
        Object[][] data = new Object[values.length][1];
        for (int i = 0; i < values.length; i++) {
            data[i][0] = values[i];
        }
        return data;
    }

    @Test(dataProvider = "numbers", groups = {"regression"})
    public void numberInputTest(String number) {
        driver.get(ConfigReader.get("url") + "inputs");
        WebElement input = new WaitUtils(driver).visible(By.cssSelector("input[type='number']"));
        input.sendKeys(number);
        Assert.assertEquals(input.getAttribute("value"), number);
    }
}
