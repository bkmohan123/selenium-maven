package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class YahooLogin {

    public static void main(String[] args) {

        WebDriver d = new ChromeDriver();

        try {
            d.manage().window().maximize();
            d.get("https://login.yahoo.com/");
            System.out.println("Yahoo login page opened");

            WebDriverWait w = new WebDriverWait(d, Duration.ofSeconds(15));

            w.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("login-username"))).sendKeys("your_email@yahoo.com");

            w.until(ExpectedConditions.elementToBeClickable(
                    By.id("login-signin"))).click();

            Thread.sleep(30000);

            if (d.findElements(By.id("login-passwd")).size() > 0) {

                System.out.println("Password page detected");

                d.findElement(By.id("login-passwd"))
                 .sendKeys("your_password");

                d.findElement(By.id("login-signin")).click();
                System.out.println("Login submitted");

            } else {
                System.out.println("OTP / verification page detected");
                System.out.println("Manual action required");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            d.quit();
        }
    }
}
