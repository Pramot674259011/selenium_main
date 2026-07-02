package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocalSeleniumApp {

    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            System.setProperty("webdriver.chrome.driver", "./src/chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.google.com");

            WebElement searchBox = driver.findElement(By.name("q"));
            searchBox.sendKeys("NPRU");
            searchBox.sendKeys(Keys.ENTER);
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}