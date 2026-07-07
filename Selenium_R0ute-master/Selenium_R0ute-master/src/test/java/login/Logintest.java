package login;

import Pages.HomePage;
import Pages.LogainPage;
import Pages.SecurePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Logintest {

    private WebDriver driver;
    private LogainPage logainPage;
    private HomePage homePage;
    private SecurePage securePage;

    @Test
    public void loginForm() {

        driver = new ChromeDriver();

        homePage = new HomePage(driver);
        logainPage = new LogainPage(driver);
        securePage = new SecurePage(driver);

        driver.get("https://the-internet.herokuapp.com/");
        homePage.clickLoginLink();
        logainPage.login("tomsmith", "SuperSecretPassword!").clickLoginButton();
        securePage.assertOnTextBox();
        driver.quit();
    }
}