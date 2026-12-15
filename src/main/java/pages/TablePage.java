package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ConfigReader;
import utils.WaitUtils;

import java.util.List;
import java.util.stream.Collectors;

public class TablePage {
    private final WebDriver driver;
    private final WaitUtils wait;

    public TablePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void open() {
        driver.get(ConfigReader.get("url") + "tables");
    }

    // First click sorts ascending, second click sorts descending
    public void clickHeader(int column) {
        wait.clickable(By.cssSelector("#table1 thead th:nth-child(" + column + ")")).click();
    }

    public List<String> getColumn(int column) {
        return driver.findElements(By.cssSelector("#table1 tbody td:nth-child(" + column + ")")).stream()
                .map(WebElement::getText).collect(Collectors.toList());
    }
}
