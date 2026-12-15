package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ElementsPage;

public class ElementsTest extends BaseClass {
    private ElementsPage page;

    @BeforeMethod(alwaysRun = true)
    public void openPage() {
        page = new ElementsPage(driver);
        page.open();
    }

    @Test(groups = {"regression"})
    public void emptyAtStartTest() {
        Assert.assertEquals(page.getCount(), 0);
    }

    @Test(groups = {"smoke", "regression"})
    public void addSingleElementTest() {
        page.add();
        Assert.assertEquals(page.getCount(), 1);
    }

    @Test(groups = {"regression"})
    public void addMultipleElementsTest() {
        page.add();
        page.add();
        Assert.assertEquals(page.getCount(), 2);
    }

    @Test(groups = {"regression"})
    public void removeElementTest() {
        page.add();
        page.add();
        page.remove();
        Assert.assertEquals(page.getCount(), 1);
    }
}
