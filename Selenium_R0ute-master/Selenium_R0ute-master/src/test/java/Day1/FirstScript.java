package Day1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstScript {

    WebDriver driver = new ChromeDriver();

    public void navigatTo() {
        //navigate to amazon
        driver.get("https://www.amazon.eg/");
        // driver.navigate().to("https://www.amazon.eg/");
        System.out.println(driver.getTitle());

//        driver.manage().window().maximize();
        driver.manage().window().setSize(new Dimension(1366, 768));

        //close
        //driver.close();

        //quite

        driver.quit();
    }
}
