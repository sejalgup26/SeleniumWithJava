package Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstSeleniumTest {

    @Test
    public void openGoogle() {
        WebDriver driver = new ChromeDriver();
        driver.get("http://15.206.16.230/dealhub/adminpanel/");
        driver.findElement(
                By.cssSelector("input[placeholder='Enter your email or username']"))
                .sendKeys("admin@g.com");

        driver.findElement(
                By.cssSelector("input[placeholder='Enter your password']"))
                .sendKeys("Admin@123");

        driver.findElement(By.xpath("//button[text()='Login']"))
                .click();
        driver.quit();
    }
}
