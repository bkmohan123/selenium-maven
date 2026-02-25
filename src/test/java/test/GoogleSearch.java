package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;

public class GoogleSearch {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.google.com");

        driver.findElement(By.name("q"))
              .sendKeys("Selenium WebDriver", Keys.ENTER);

        String title = driver.getTitle();
        System.out.println("Title: " + title);

        if (title.contains("Selenium")) {
            System.out.println("TEST PASS");
        } else {
            System.out.println("TEST FAIL");
        }

        driver.quit();
    }
}
