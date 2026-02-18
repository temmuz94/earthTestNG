package org.example;
import org.testng.Assert;
import org.testng.annotations.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class EarthCamLoginValidationTestNG {

    private WebDriver driver;

    private final By emailXpath = By.xpath("/html/body/div[1]/div[3]/div/div/form/div/div/section[1]/div/label/input");
    private final By passXpath  = By.xpath("/html/body/div[1]/div[3]/div/div/form/div/div/section[2]/div/label/input");
    private final By loginXpath = By.xpath("/html/body/div[1]/div[3]/div/div/form/div/div/div[3]/div/button");

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.earthcam.com/myearthcam/login.php");
    }

    @Test
    public void blankLoginShowsValidation() {
        WebElement email = driver.findElement(emailXpath);
        WebElement pass  = driver.findElement(passXpath);
        WebElement login = driver.findElement(loginXpath);

        String urlBefore = driver.getCurrentUrl();

        email.click();
        email.sendKeys(Keys.TAB);

        pass.click();
        pass.sendKeys(Keys.TAB);

        login.click();

        String emailMsg = email.getAttribute("validationMessage");
        Assert.assertNotNull(emailMsg);
        Assert.assertFalse(emailMsg.isEmpty(), "Expected HTML5 required validation message for email");

        Assert.assertEquals(driver.getCurrentUrl(), urlBefore, "Should stay on login page when blank");
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (driver != null) driver.quit();
    }
}
