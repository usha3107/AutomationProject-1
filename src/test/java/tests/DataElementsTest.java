package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ElementsPage;

/** 35 runs: adding and removing different numbers of elements. */
public class DataElementsTest extends BaseClass {

    @DataProvider(name = "addCounts")
    public Object[][] addCounts() {
        Object[][] data = new Object[20][1];
        for (int i = 0; i < 20; i++) {
            data[i][0] = i + 1;
        }
        return data;
    }

    @DataProvider(name = "addRemove")
    public Object[][] addRemove() {
        return new Object[][] {{1, 1}, {2, 1}, {2, 2}, {3, 1}, {3, 2}, {3, 3}, {4, 1}, {4, 2},
                {4, 4}, {5, 1}, {5, 3}, {5, 5}, {6, 2}, {8, 4}, {10, 5}};
    }

    private ElementsPage addElements(int count) {
        ElementsPage page = new ElementsPage(driver);
        page.open();
        for (int i = 0; i < count; i++) {
            page.add();
        }
        return page;
    }

    @Test(dataProvider = "addCounts", groups = {"regression"})
    public void addElementsTest(int count) {
        Assert.assertEquals(addElements(count).getCount(), count);
    }

    @Test(dataProvider = "addRemove", groups = {"regression"})
    public void addThenRemoveTest(int add, int remove) {
        ElementsPage page = addElements(add);
        for (int i = 0; i < remove; i++) {
            page.remove();
        }
        Assert.assertEquals(page.getCount(), add - remove);
    }
}
