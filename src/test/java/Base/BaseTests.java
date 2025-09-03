package Base;

import Pages.CartPage;
import Pages.Homepage;
import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public class BaseTests {

    public WebDriver driver;
    public WebDriverWait wait;

    public CartPage cartPage;
    public LoginPage loginPage;
    public Homepage homepage;
    public ExcelReader excelReader;

    @BeforeClass
    public void setUp(){
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
}
