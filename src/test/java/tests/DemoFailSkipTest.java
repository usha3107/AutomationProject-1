package tests;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ConfigReader;

/**
 * Shows how failed and skipped tests look in the report.
 * 10 runs fail on purpose and 5 are skipped on purpose.
 */
public class DemoFailSkipTest extends BaseClass {

    // Each expected title is deliberately wrong
    @DataProvider(name = "wrongTitles")
    public Object[][] wrongTitles() {
        return new Object[][] {{"login"}, {"tables"}, {"dropdown"}, {"checkboxes"}, {"inputs"},
                {"key_presses"}, {"add_remove_elements/"}, {"broken_images"}, {"status_codes"}};
    }

    @Test(dataProvider = "wrongTitles", groups = {"demo"})
    public void intentionalFailureTest(String path) {
        driver.get(ConfigReader.get("url") + path);
        Assert.assertEquals(driver.getTitle(), "Wrong Title", "Intentional failure for demo");
    }

    // A real defect: this practice page has broken images by design
    @Test(groups = {"demo"})
    public void brokenImagesTest() {
        driver.get(ConfigReader.get("url") + "broken_images");
        for (WebElement img : driver.findElements(By.cssSelector(".example img"))) {
            Assert.assertNotEquals(img.getAttribute("naturalWidth"), "0",
                    "Broken image: " + img.getAttribute("src"));
        }
    }

    @DataProvider(name = "skipped")
    public Object[][] skipped() {
        return new Object[][] {{"Forgot password"}, {"File upload"}, {"File download"},
                {"Drag and drop"}, {"Multiple windows"}};
    }

    @Test(dataProvider = "skipped", groups = {"demo"})
    public void notYetAutomatedTest(String feature) {
        throw new SkipException(feature + ": not automated yet");
    }
}
