package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Common locators
    protected By homeLink = By.xpath("//a[contains(text(),'Home')]");
    protected By loginLink = By.id("login2");
    protected By signUpLink = By.id("signin2");
    protected By cartLink = By.id("cartur");
    protected By logoutLink = By.id("logout2");
    protected By welcomeUser = By.id("nameofuser");

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickElement(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void enterText(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    public String getElementText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    public boolean isElementDisplayed(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getAlertText() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        return alert.getText();
    }

    public void acceptAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

    public void dismissAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
    }

    public void waitForElement(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void clickHomeLink() {
        clickElement(homeLink);
    }

    public void clickLoginLink() {
        clickElement(loginLink);
    }

    public void clickSignUpLink() {
        clickElement(signUpLink);
    }

    public void clickCartLink() {
        clickElement(cartLink);
    }

    public void clickLogoutLink() {
        clickElement(logoutLink);
    }

    public boolean isLoggedIn() {
        return isElementDisplayed(welcomeUser);
    }

    public String getWelcomeMessage() {
        return getElementText(welcomeUser);
    }
}