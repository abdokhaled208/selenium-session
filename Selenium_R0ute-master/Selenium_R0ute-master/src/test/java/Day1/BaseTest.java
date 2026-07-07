package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class BaseTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().window().maximize();
        String title = driver.getTitle();

        System.out.println("Title: " + title);
//        By inputlink = By.cssSelector("a[href='/inputs']");
//        driver.findElement(inputlink).click();
//        driver.findElement(By.linkText("Inputs")).click();

        List<WebElement> links = driver.findElements(By.xpath("//ul/li"));
//        List<WebElement> links = driver.findElements(By.cssSelector("ul>li"));
//        for (WebElement link : links) {
//            link.getSize();
//
//        }
        System.out.println("Number of Link: " + links.size());

        driver.quit();
    }
}
