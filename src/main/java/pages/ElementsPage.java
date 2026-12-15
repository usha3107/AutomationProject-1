package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import utils.WaitUtils;

public class ElementsPage {
    private final WebDriver driver;
    private final WaitUtils wait;

    private final By addButton = By.cssSelector("button[onclick='addElement()']");
    private final By deleteButtons = By.className("added-manually");

    public ElementsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void open() {
        driver.get(ConfigReader.get("url") + "add_remove_elements/");
    }

    public void add() {
        wait.clickable(addButton).click();
    }

    public void remove() {
        wait.clickable(deleteButtons).click();
    }

    public int getCount() {
        return driver.findElements(deleteButtons).size();
    }
}
