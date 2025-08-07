package tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
public class LoginTest {
    WebDriver driver;
    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @Test
    public void loginPageTitleTest() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
        String actualTitle = driver.getTitle();
        System.out.println("Page title is: " + actualTitle);
        Assert.assertEquals(actualTitle, "Practice Test Login Page");  // Example title
    }
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}