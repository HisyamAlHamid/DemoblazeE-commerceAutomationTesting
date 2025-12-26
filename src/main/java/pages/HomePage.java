package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage extends BasePage {

    // Category locators
    private By phonesCategory = By.xpath("//a[text()='Phones']");
    private By laptopsCategory = By.xpath("//a[text()='Laptops']");
    private By monitorsCategory = By.xpath("//a[text()='Monitors']");

    // Product locators
    private By productLinks = By.cssSelector(".card-title a");
    private By nextButton = By.id("next2");
    private By previousButton = By.id("prev2");

    // Carousel locators
    private By carouselIndicators = By.cssSelector(".carousel-indicators li");
    private By carouselItems = By.cssSelector(".carousel-item");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void navigateToHomePage(String url) {
        driver.get(url);
    }

    public void selectPhonesCategory() {
        clickElement(phonesCategory);
        try {
            Thread.sleep(1000); // Wait for products to load
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void selectLaptopsCategory() {
        clickElement(laptopsCategory);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void selectMonitorsCategory() {
        clickElement(monitorsCategory);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void clickProduct(String productName) {
        By productLocator = By.xpath("//a[contains(text(),'" + productName + "')]");
        clickElement(productLocator);
    }

    public int getProductCount() {
        List<WebElement> products = driver.findElements(productLinks);
        return products.size();
    }

    public void clickNextButton() {
        clickElement(nextButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void clickPreviousButton() {
        clickElement(previousButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public boolean isCarouselDisplayed() {
        return isElementDisplayed(carouselIndicators);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isHomePageLoaded() {
        return isElementDisplayed(phonesCategory) &&
                isElementDisplayed(laptopsCategory) &&
                isElementDisplayed(monitorsCategory);
    }
}