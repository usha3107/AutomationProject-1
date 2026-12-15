package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utils.ConfigReader;
import utils.WaitUtils;

public class ControlsPage {
    private final WebDriver driver;
    private final WaitUtils wait;

    public ControlsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void open(String path) {
        driver.get(ConfigReader.get("url") + path);
    }

    private Select dropdown() {
        return new Select(wait.visible(By.id("dropdown")));
    }

    public void selectOption(String text) {
        dropdown().selectByVisibleText(text);
    }

    public String getSelectedOption() {
        return dropdown().getFirstSelectedOption().getText();
    }

    // index 0 = first checkbox, 1 = second
    public WebElement checkbox(int index) {
        wait.visible(By.id("checkboxes"));
        return driver.findElements(By.cssSelector("#checkboxes input")).get(index);
    }
}
