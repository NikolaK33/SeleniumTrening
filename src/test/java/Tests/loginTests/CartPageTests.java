package Tests.loginTests;

import Base.BaseTests;
import Pages.CartPage;
import Pages.Homepage;
import Pages.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class CartPageTests extends BaseTests {

    @BeforeMethod
    public void pageSetUp() throws IOException {
        driver.get("https://saucedemo.com/");
        homepage = new Homepage(driver);
        cartPage = new CartPage(driver);
        loginPage = new LoginPage(driver);

        loginPage.usernameField.clear();
        loginPage.usernameField.sendKeys("standard_user");
        loginPage.passwordField.clear();
        loginPage.passwordField.sendKeys("secret_sauce");
        loginPage.loginButton.click();
    }

    @Test
    public void validCheckoutTest() throws InterruptedException {
        for (int i = 0; i < 2; i++) {
            homepage.addToCartBtns.get(i).click();
        }

        homepage.shoppingCartBtn.click();
        wait.until(ExpectedConditions.urlContains("cart.html"));

        Assert.assertTrue(cartPage.cartItemList.getFirst().isDisplayed());
        Assert.assertTrue(cartPage.cartItemList.get(1).isDisplayed());

        cartPage.checkoutBtn.click();

        cartPage.yourInformationPageInputs.getFirst().sendKeys("Nikola");
        cartPage.yourInformationPageInputs.get(1).sendKeys("Bootcampt");
        cartPage.yourInformationPageInputs.get(2).sendKeys("11000");

        cartPage.continueBtn.click();

        Assert.assertTrue(cartPage.summaryInfo.isDisplayed());

        cartPage.finishBtn.click();

        Assert.assertEquals(cartPage.headerMsg.getText(), "Thank you for your order!");
        Assert.assertEquals(cartPage.subHeader.getText(), "Your order has been dispatched, and will arrive just as fast as the pony can get there!");

        cartPage.backToProducts.click();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }
}
