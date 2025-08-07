package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AssertionsAndWaitsTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void verifyPageTitle() {
        driver.get("https://example.com");
        String actualTitle = driver.getTitle();
        String expectedTitle = "Example Domain";
        Assert.assertEquals(actualTitle, expectedTitle, "Page title did not match!");
    }

    @Test
    public void explicitWaitForElement() {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
        driver.findElement(By.cssSelector("#start button")).click();

        WebElement finishText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
        );

        Assert.assertTrue(finishText.getText().contains("Hello"), "Expected text not found after wait.");
    }

    @Test
    public void checkboxInteraction() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox'][1]"));
        checkbox.click();
        Assert.assertTrue(checkbox.isSelected(), "Checkbox should be selected.");
    }

    @Test
    public void hoverOverMenu() {
        driver.get("https://demoqa.com/menu");
        WebElement menuItem = driver.findElement(By.linkText("Main Item 2"));

        Actions actions = new Actions(driver);
        actions.moveToElement(menuItem).perform();

        WebElement subMenu = driver.findElement(By.linkText("SUB SUB LIST »"));
        Assert.assertTrue(subMenu.isDisplayed(), "Submenu should be visible after hover.");
    }

    @Test
    public void compareSleepAndWebDriverWait() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

        driver.findElement(By.cssSelector("#start button")).click();

        // Using Thread.sleep (not recommended)
        Thread.sleep(5000);

        // Now with WebDriverWait (preferred)
        WebElement finishText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
        );

        Assert.assertTrue(finishText.getText().contains("Hello"), "Expected text not found after WebDriverWait.");
    }
}