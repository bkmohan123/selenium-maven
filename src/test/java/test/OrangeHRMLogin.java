package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class OrangeHRMLogin {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://opensource-demo.orangehrmlive.com/");

            // Explicit wait
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));

            // Wait for username field
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")))
                .sendKeys("Admin");

            // Wait for password field
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")))
                .sendKeys("admin123");

            // Click login
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@type='submit']"))).click();

            System.out.println("Login successful");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
