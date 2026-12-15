package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ControlsPage;

public class ControlsTest extends BaseClass {

    @DataProvider(name = "options")
    public Object[][] options() {
        return new Object[][] {{"Option 1"}, {"Option 2"}};
    }

    @Test(dataProvider = "options", groups = {"regression"})
    public void dropdownTest(String option) {
        ControlsPage page = new ControlsPage(driver);
        page.open("dropdown");
        page.selectOption(option);
        Assert.assertEquals(page.getSelectedOption(), option);
    }

    @Test(groups = {"smoke", "regression"})
    public void checkboxTest() {
        ControlsPage page = new ControlsPage(driver);
        page.open("checkboxes");
        page.checkbox(0).click();
        Assert.assertTrue(page.checkbox(0).isSelected());
        page.checkbox(1).click();
        Assert.assertFalse(page.checkbox(1).isSelected());
    }
}
