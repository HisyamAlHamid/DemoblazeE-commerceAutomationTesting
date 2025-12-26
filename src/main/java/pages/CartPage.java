package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {

    // Cart locators
    private By cartItems = By.cssSelector(".success");
    private By totalPrice = By.id("totalp");
    private By placeOrderButton = By.xpath("//button[text()='Place Order']");
    private By deleteButtons = By.xpath("//a[text()='Delete']");

    // Place order modal locators
    private By orderModal = By.id("orderModal");
    private By nameField = By.id("name");
    private By countryField = By.id("country");
    private By cityField = By.id("city");
    private By cardField = By.id("card");
    private By monthField = By.id("month");
    private By yearField = By.id("year");
    private By purchaseButton = By.xpath("//button[text()='Purchase']");
    private By closeOrderButton = By.xpath("//div[@id='orderModal']//button[text()='Close']");

    // Success modal locators
    private By successModal = By.cssSelector(".sweet-alert");
    private By successMessage = By.cssSelector(".sweet-alert h2");
    private By confirmButton = By.cssSelector(".confirm");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToCart() {
        clickCartLink();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public int getCartItemCount() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }

    public String getTotalPrice() {
        return getElementText(totalPrice);
    }

    public void clickPlaceOrder() {
        clickElement(placeOrderButton);
        waitForElement(orderModal);
    }

    public void deleteFirstItem() {
        List<WebElement> deleteButtonsList = driver.findElements(deleteButtons);
        if (!deleteButtonsList.isEmpty()) {
            deleteButtonsList.get(0).click();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean isCartEmpty() {
        return getCartItemCount() == 0;
    }

    // Place order methods
    public void enterName(String name) {
        enterText(nameField, name);
    }

    public void enterCountry(String country) {
        enterText(countryField, country);
    }

    public void enterCity(String city) {
        enterText(cityField, city);
    }

    public void enterCard(String card) {
        enterText(cardField, card);
    }

    public void enterMonth(String month) {
        enterText(monthField, month);
    }

    public void enterYear(String year) {
        enterText(yearField, year);
    }

    public void clickPurchaseButton() {
        clickElement(purchaseButton);
        waitForElement(successModal);
    }

    public void closeOrderModal() {
        clickElement(closeOrderButton);
    }

    public void fillOrderForm(String name, String country, String city,
                              String card, String month, String year) {
        enterName(name);
        enterCountry(country);
        enterCity(city);
        enterCard(card);
        enterMonth(month);
        enterYear(year);
    }

    public boolean isOrderModalDisplayed() {
        return isElementDisplayed(orderModal);
    }

    public boolean isSuccessModalDisplayed() {
        return isElementDisplayed(successModal);
    }

    public String getSuccessMessage() {
        return getElementText(successMessage);
    }

    public void clickConfirmButton() {
        clickElement(confirmButton);
    }

    public void completeOrder(String name, String country, String city,
                              String card, String month, String year) {
        clickPlaceOrder();
        fillOrderForm(name, country, city, card, month, year);
        clickPurchaseButton();
    }
}