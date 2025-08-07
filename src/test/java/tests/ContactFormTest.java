package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContactFormTest {
    public static void main(String[] args) {
        // Set path to your chromedriver
//        System.setProperty("webdriver.chrome.driver", "C:\\Users\\admin\\Desktop\\sele-java\\drivers\\chromedriver.exe");


        WebDriver driver = new ChromeDriver();
        driver.get("C:\\Users\\admin\\Desktop\\sele\\index.html"); // Change to your actual path

        // Test Data
        String[][] testData = {
                {"John Doe", "john@example.com", "1234567890", "Hello, this is a test."},
                {"", "john@example.com", "1234567890", "Missing name"},
                {"Jane", "invalidemail", "1234567890", "Bad email format"},
                {"Tom", "tom@example.com", "12345", "Short phone number"},
                {"Alice", "alice@example.com", "1234567890", ""}
        };

        for (int i = 0; i < testData.length; i++) {
            System.out.println("\nRunning test case: " + (i + 1));

            driver.navigate().refresh(); // Reset form between tests

            WebElement name = driver.findElement(By.id("name"));
            WebElement email = driver.findElement(By.id("email"));
            WebElement phone = driver.findElement(By.id("phone"));
            WebElement message = driver.findElement(By.id("message"));
            WebElement submit = driver.findElement(By.tagName("button"));

            name.sendKeys(testData[i][0]);
            email.sendKeys(testData[i][1]);
            phone.sendKeys(testData[i][2]);
            message.sendKeys(testData[i][3]);

            submit.click();

            try {
                Thread.sleep(1000); // Wait for JS validation and messages
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            WebElement formMessage = driver.findElement(By.id("formMessage"));
            String msg = formMessage.getText();
            System.out.println("Result Message: " + msg);
        }

        driver.quit();
    }
}
