package Tests.loginTests;

import Base.BaseTests;
import Base.ExcelReader;
import Pages.Homepage;
import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HomepageTests extends BaseTests {

    @BeforeMethod
    public void pageSetUp() throws IOException {
        driver.get("https://saucedemo.com/");
        homepage = new Homepage(driver);
        loginPage = new LoginPage(driver);

        loginPage.usernameField.clear();
        loginPage.usernameField.sendKeys("standard_user");
        loginPage.passwordField.clear();
        loginPage.passwordField.sendKeys("secret_sauce");
        loginPage.loginButton.click();
    }

    //addItemsToCart

    @Test
    public void addAllItemsToCartAndRemoveIt() throws InterruptedException {
        for (int i = 0; i < homepage.addToCartBtns.size(); i++) {
            homepage.addToCartBtns.get(i).click();
        }
        Assert.assertEquals(homepage.shoppingCartBadge.getFirst().getText(), "6");

        for (int j = 0; j < homepage.addToCartBtns.size(); j++) {
            homepage.addToCartBtns.get(j).click();
        }

        Assert.assertTrue(homepage.shoppingCartBadge.isEmpty());
    }

    //sortItems

    @Test
    public void sortItemsWithAllOptions() throws InterruptedException {

        Select select = new Select(homepage.sortDropdown);

        select.selectByValue("za");
        Assert.assertTrue(homepage.zToAChecker());
        Thread.sleep(500);

        select.selectByValue("az");
        Assert.assertTrue(homepage.aToZChecker());
        Thread.sleep(500);

        select.selectByValue("lohi");
        Assert.assertTrue(homepage.lowToHighChecker());
        Thread.sleep(500);

        select.selectByValue("hilo");
        Assert.assertTrue(homepage.highToLowChecker());
        Thread.sleep(500);
    }


}
