package Tests.loginTests;

import Base.BaseTests;
import Base.ExcelReader;
import Pages.Homepage;
import Pages.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Objects;

public class LoginTests extends BaseTests {

    @BeforeMethod
    public void pageSetUp() throws IOException {
        driver.get("https://saucedemo.com/");

        excelReader = new ExcelReader("C:\\Users\\krsma\\Desktop\\QA\\logintests.xlsx");
        homepage = new Homepage(driver);
        loginPage = new LoginPage(driver);
    }

    @Test
    public void validLogin() throws InterruptedException {
        loginPage.usernameField.clear();
        loginPage.usernameField.sendKeys("standard_user");
        loginPage.passwordField.clear();
        loginPage.passwordField.sendKeys("secret_sauce");
        loginPage.loginButton.click();

        Thread.sleep(2000);
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Test
    public void invalidLoginWrongPassword() {
        loginPage.usernameField.clear();
        loginPage.usernameField.sendKeys("standard_user");
        loginPage.passwordField.clear();
        loginPage.passwordField.sendKeys("wrong_sauce");
        loginPage.loginButton.click();

        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        String err = loginPage.errorMessage.getText().trim();
        Assert.assertTrue(err.contains("Epic sadface: Username and password do not match any user in this service"));
    }

    @Test
    public void invalidLoginWrongUsername() {
        loginPage.usernameField.clear();
        loginPage.usernameField.sendKeys("wrong_user");
        loginPage.passwordField.clear();
        loginPage.passwordField.sendKeys("secret_sauce");
        loginPage.loginButton.click();

        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        String err = loginPage.errorMessage.getText().trim();
        Assert.assertTrue(err.contains("Epic sadface: Username and password do not match any user in this service"));
    }

    @Test
    public void excelLoginTest() throws InterruptedException {

        for (int i = 0; i <= excelReader.getLastRow("Sheet1"); i++) {
            String username = excelReader.getStringData("Sheet1", i, 0);
            loginPage.usernameField.clear();
            loginPage.usernameField.sendKeys(username);
            String password = excelReader.getStringData("Sheet1", i, 1);
            loginPage.passwordField.clear();
            loginPage.passwordField.sendKeys(password);
            loginPage.loginButton.click();

            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("inventory.html"),
                    ExpectedConditions.urlToBe("https://www.saucedemo.com/")
            ));

            if(Objects.requireNonNull(driver.getCurrentUrl()).contains("inventory.html")){
                System.out.println(username + " is successfully logged");
                try {
                    homepage.hamburgerBtn.click();
                    wait.until(ExpectedConditions.visibilityOf(homepage.logoutBtn));
                    homepage.logoutBtn.click();
                } catch (Exception e) {
                    System.out.println("Logout is not successful for: " + username);
                    throw new RuntimeException(e);
                }
            } else if (driver.getCurrentUrl().equals("https://www.saucedemo.com/")){
                System.out.println("Login is not successfully: " + username + ", Reason: " + loginPage.errorMessage.getText());
            }
            driver.get("https://www.saucedemo.com/");
        }
    }

}
