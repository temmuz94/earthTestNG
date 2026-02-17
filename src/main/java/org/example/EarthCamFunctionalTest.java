package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EarthCamFunctionalTest {

    public static void main(String[] args) throws InterruptedException {

        // Start browser
        WebDriver driver = new ChromeDriver();

        // Open EarthCam homepage
        driver.get("https://www.earthcam.com/");
        driver.manage().window().maximize();

        Thread.sleep(2000);

        // Click "My EarthCam"
        driver.findElement(By.linkText("My EarthCam")).click();

        Thread.sleep(2000);

        // Click "Login"
        driver.findElement(By.linkText("Login")).click();

        Thread.sleep(2000);

        // Verify login page opened
        String url = driver.getCurrentUrl();

        System.out.println("Current URL: " + url);

        if (url.toLowerCase().contains("login")) {
            System.out.println("PASS: Login page opened successfully");
        } else {
            System.out.println("FAIL: Login page not opened");
        }

        // Close browser
        driver.quit();
    }
}
