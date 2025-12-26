package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    // Product details locators
    private By productName = By.cssSelector(".name");
    private By productPrice = By.cssSelector(".price-container");
    private By productDescription = By.cssSelector("#more-information p");
    private By productImage = By.cssSelector(".product-content img");
    private By addToCartButton = By.xpath("//a[text()='Add to cart']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getElementText(productName);
    }

    public String getProductPrice() {
        return getElementText(productPrice);
    }

    public String getProductDescription() {
        return getElementText(productDescription);
    }

    public boolean isProductImageDisplayed() {
        return isElementDisplayed(productImage);
    }

    public void clickAddToCart() {
        clickElement(addToCartButton);
        try {
            Thread.sleep(1000); // Wait for add to cart to process
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public String getAddToCartAlertMessage() {
        return getAlertText();
    }

    public void acceptAddToCartAlert() {
        acceptAlert();
    }

    public boolean isAddToCartButtonDisplayed() {
        return isElementDisplayed(addToCartButton);
    }

    public boolean isProductDetailsLoaded() {
        return isElementDisplayed(productName) &&
                isElementDisplayed(productPrice) &&
                isElementDisplayed(addToCartButton);
    }
}