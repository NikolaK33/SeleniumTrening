package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "div.cart_item")
    public List<WebElement> cartItemList;

    @FindBy(id = "checkout")
    public WebElement checkoutBtn;

    // yourInfoPage

    @FindBy(css = "input.form_input")
    public List<WebElement> yourInformationPageInputs;

    @FindBy(id = "continue")
    public WebElement continueBtn;

    //overviewPage

    @FindBy(className = "summary_info")
    public WebElement summaryInfo;

    @FindBy(id = "finish")
    public WebElement finishBtn;

    //completePage

    @FindBy(className = "complete-header")
    public WebElement headerMsg;

    @FindBy(className = "complete-text")
    public WebElement subHeader;

    @FindBy(id = "back-to-products")
    public WebElement backToProducts;

}
