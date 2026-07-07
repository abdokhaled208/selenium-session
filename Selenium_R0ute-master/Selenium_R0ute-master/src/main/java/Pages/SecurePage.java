package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecurePage {

    private final WebDriver driver;

    public SecurePage(WebDriver driver) {
        this.driver = driver;
    }

    private final String text = "Secure Area";

    private final By textBox = By.xpath("//h2[contains(.,'Secure Area')]");

    public SecurePage assertOnTextBox() {

        // assert loctor "textBox" = value = "Secure Area "
        String actualText = driver.findElement(textBox).getText();
        String expectedText = text;
        if (!actualText.equals(expectedText)) {
            System.out.println("Assertion Failed: text is correct");
        } else {
            System.out.println("Assertion Passed: text is incorrect");
        }
        return this;
    }
}
