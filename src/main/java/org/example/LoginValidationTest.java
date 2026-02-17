package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginValidationTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            driver.get("https://www.earthcam.com/myearthcam/login.php");
            driver.manage().window().maximize();

            // Your working XPaths
            WebElement email = driver.findElement(By.xpath("/html/body/div[1]/div[3]/div/div/form/div/div/section[1]/div/label/input"));
            WebElement password = driver.findElement(By.xpath("/html/body/div[1]/div[3]/div/div/form/div/div/section[2]/div/label/input"));
            WebElement login = driver.findElement(By.xpath("/html/body/div[1]/div[3]/div/div/form/div/div/div[3]/div/button"));

            String urlBefore = driver.getCurrentUrl();

            System.out.println("\n========== EarthCam Login Validation Report ==========\n");

            // STEP 1: Email validation
            System.out.println("Step 1: Click Email field without entering data");
            email.click();
            email.sendKeys(Keys.TAB);

            String emailMsg = email.getAttribute("validationMessage");

            if (emailMsg != null && !emailMsg.isEmpty()) {
                System.out.println("Result: " + emailMsg);
                System.out.println("Status: PASS\n");
            } else {
                System.out.println("Result: No validation message detected");
                System.out.println("Status: FAIL\n");
            }

            // STEP 2: Password validation
            System.out.println("Step 2: Click Password field without entering data");
            password.click();
            password.sendKeys(Keys.TAB);

            String passMsg = password.getAttribute("validationMessage");

            if (passMsg != null && !passMsg.isEmpty()) {
                System.out.println("Result: " + passMsg);
                System.out.println("Status: PASS\n");
            } else {
                System.out.println("Result: No validation message detected");
                System.out.println("Status: FAIL\n");
            }

            // STEP 3: Click login button
            System.out.println("Step 3: Click Login button with blank fields");
            login.click();

            Thread.sleep(1500);

            String urlAfter = driver.getCurrentUrl();

            if (urlBefore.equals(urlAfter)) {
                System.out.println("Result: Login prevented, stayed on login page");
                System.out.println("Status: PASS\n");
                System.out.println("OVERALL RESULT: PASS");
            } else {
                System.out.println("Result: Navigated away unexpectedly");
                System.out.println("Status: FAIL\n");
                System.out.println("OVERALL RESULT: FAIL");
            }

            System.out.println("\n=====================================================\n");

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        }

        driver.quit();
    }
}
