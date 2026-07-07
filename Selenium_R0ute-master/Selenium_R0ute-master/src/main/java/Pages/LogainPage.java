package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogainPage {

    private final WebDriver driver;

    public LogainPage(WebDriver driver) {
        this.driver = driver;
    }

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginButton = By.className("radius");

    public LogainPage login(String userName, String pass) {

        driver.findElement(username).sendKeys(userName);
        driver.findElement(password).sendKeys(pass);

        return this;
    }

    public LogainPage clickLoginButton() {
        driver.findElement(loginButton).click();
        return this;
    }
}