import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EarthCamLoginValidationTestNG {

    WebDriver driver;

    By emailXpath = By.xpath("/html/body/div[1]/div[3]/div/div/form/div/div/section[1]/div/label/input");
    By passwordXpath = By.xpath("/html/body/div[1]/div[3]/div/div/form/div/div/section[2]/div/label/input");
    By loginButtonXpath = By.xpath("/html/body/div[1]/div[3]/div/div/form/div/div/div[3]/div/button");

    // Runs BEFORE each test
    @BeforeMethod
    public void setup() {

        System.out.println("Opening browser and navigating to login page...");

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.earthcam.com/myearthcam/login.php");
    }

    // Actual test
    @Test
    public void blankLoginValidationTest() throws InterruptedException {

        System.out.println("Executing login validation test...");

        WebElement email = driver.findElement(emailXpath);
        WebElement password = driver.findElement(passwordXpath);
        WebElement loginButton = driver.findElement(loginButtonXpath);

        String urlBefore = driver.getCurrentUrl();

        // Leave blank
        email.click();
        email.sendKeys(Keys.TAB);

        password.click();
        password.sendKeys(Keys.TAB);

        loginButton.click();

        Thread.sleep(1000);

        String urlAfter = driver.getCurrentUrl();

        String emailValidationMessage = email.getAttribute("validationMessage");

        System.out.println("Validation Message: " + emailValidationMessage);

        // Assertion (PASS or FAIL)
        Assert.assertEquals(urlAfter, urlBefore, "Login should not proceed with blank fields");

        Assert.assertTrue(emailValidationMessage.length() > 0, "Validation message should appear");

        System.out.println("Test Passed: Login prevented with blank fields.");
    }

    // Runs AFTER each test
    @AfterMethod
    public void teardown() {

        System.out.println("Closing browser...");

        driver.quit();
    }
}
