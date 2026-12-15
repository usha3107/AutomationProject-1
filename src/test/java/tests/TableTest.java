package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.TablePage;

import java.util.*;
import java.util.stream.Collectors;

public class TableTest extends BaseClass {
    private static final int LAST_NAME = 1;
    private static final int DUE = 4;
    private TablePage table;

    @BeforeMethod(alwaysRun = true)
    public void openPage() {
        table = new TablePage(driver);
        table.open();
    }

    private List<Double> dues() {
        return table.getColumn(DUE).stream()
                .map(s -> Double.parseDouble(s.replace("$", ""))).collect(Collectors.toList());
    }

    @Test(groups = {"smoke", "regression"})
    public void rowCountTest() {
        Assert.assertEquals(table.getColumn(LAST_NAME).size(), 4);
    }

    @Test(groups = {"regression"})
    public void sortByNameAscendingTest() {
        table.clickHeader(LAST_NAME);
        List<String> expected = new ArrayList<>(table.getColumn(LAST_NAME));
        Collections.sort(expected);
        Assert.assertEquals(table.getColumn(LAST_NAME), expected);
    }

    @Test(groups = {"regression"})
    public void sortByNameDescendingTest() {
        table.clickHeader(LAST_NAME);
        table.clickHeader(LAST_NAME);
        List<String> expected = new ArrayList<>(table.getColumn(LAST_NAME));
        expected.sort(Collections.reverseOrder());
        Assert.assertEquals(table.getColumn(LAST_NAME), expected);
    }

    @Test(groups = {"regression"})
    public void sortByDueLowToHighTest() {
        table.clickHeader(DUE);
        List<Double> expected = new ArrayList<>(dues());
        Collections.sort(expected);
        Assert.assertEquals(dues(), expected);
    }

    @Test(groups = {"regression"})
    public void sortByDueHighToLowTest() {
        table.clickHeader(DUE);
        table.clickHeader(DUE);
        List<Double> expected = new ArrayList<>(dues());
        expected.sort(Collections.reverseOrder());
        Assert.assertEquals(dues(), expected);
    }
}
