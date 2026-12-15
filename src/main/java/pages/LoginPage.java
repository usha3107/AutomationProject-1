package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import utils.WaitUtils;

public class LoginPage {
    private final WebDriver driver;
    private final WaitUtils wait;

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By logoutButton = By.cssSelector("a[href='/logout']");
    private final By message = By.id("flash");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void open() {
        driver.get(ConfigReader.get("url") + "login");
    }

    public void login(String user, String pass) {
        open();
        wait.visible(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        wait.clickable(loginButton).click();
    }

    public void logout() {
        wait.clickable(logoutButton).click();
    }

    public String getMessage() {
        return wait.visible(message).getText();
    }

    public boolean isLoginPageDisplayed() {
        return wait.isDisplayed(loginButton);
    }
}
