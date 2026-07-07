package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private final WebDriver driver; // Global filed

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators

    private final By loginlink = By.linkText("Form Authentication");

    public void clickLoginLink() {
        driver.findElement(loginlink).click();
    }


}
