package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v137.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Homepage {

    public WebDriver driver;

    public Homepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "button[type='button']")
    public WebElement hamburgerBtn;

    @FindBy(id = "logout_sidebar_link")
    public WebElement logoutBtn;

    @FindBy(css = "button.btn_inventory")
    public List<WebElement> addToCartBtns;

    @FindBy(css = ".shopping_cart_badge")
    public List<WebElement> shoppingCartBadge;

    @FindBy(css = "select.product_sort_container")
    public WebElement sortDropdown;

    @FindBy(css = ".inventory_item_name")
    public List<WebElement> inventoryItemName;

    @FindBy(css = ".inventory_item_price")
    public List<WebElement> getInventoryItemPrice;

    @FindBy(id = "shopping_cart_container")
    public WebElement shoppingCartBtn;

    //==========================================
    //Sorting

    public boolean zToAChecker(){
        List<String> actualNames = inventoryItemName.stream()
                .map(WebElement::getText)
                .toList();

        List<String> expectedNames = new ArrayList<>(actualNames);
        expectedNames.sort(Comparator.reverseOrder());

        if(!actualNames.equals(expectedNames)){
            System.out.println("Items are not sorted correctly from Z to A!");
            return false;
        } else {
            System.out.println("Items are sorted correctly from Z to A!");
            return true;
        }
    }
    public boolean aToZChecker(){
        List<String> actualNames = inventoryItemName.stream()
                .map(WebElement::getText)
                .toList();

        List<String> expectedNames = new ArrayList<>(actualNames);
        expectedNames.sort(Comparator.naturalOrder());

        if(!actualNames.equals(expectedNames)){
            System.out.println("Items are not sorted correctly from Z to A!");
            return false;
        } else {
            System.out.println("Items are sorted correctly from A to Z!");
            return true;
        }
    }

    public boolean lowToHighChecker(){

        List<Double> actualPrices = new ArrayList<>();
        for (WebElement aP : getInventoryItemPrice){
            String priceText = aP.getText().replace("$", "").trim();
            actualPrices.add(Double.parseDouble(priceText));
        }

        List<Double> lohiPrices = new ArrayList<>(actualPrices);
        lohiPrices.sort(Comparator.naturalOrder());

        if(!actualPrices.equals(lohiPrices)){
            System.out.println("Items are not sorted correctly from Low to High");
            return false;
        } else {
            System.out.println("Items are sorted correctly from Low to High");
            return true;
        }
    }

    public boolean highToLowChecker(){

        List<Double> actualPrices = new ArrayList<>();
        for (WebElement aP : getInventoryItemPrice){
            String priceText = aP.getText().replace("$", "").trim();
            actualPrices.add(Double.parseDouble(priceText));
        }

        List<Double> hiloPrices = new ArrayList<>(actualPrices);
        hiloPrices.sort(Comparator.reverseOrder());

        if(!actualPrices.equals(hiloPrices)){
            System.out.println("Items are not sorted correctly from High to Low");
            return false;
        } else {
            System.out.println("Items are sorted correctly from High to Low");
            return true;
        }
    }
}
