package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // Login modal locators
    private By loginModal = By.id("logInModal");
    private By usernameField = By.id("loginusername");
    private By passwordField = By.id("loginpassword");
    private By loginButton = By.xpath("//button[text()='Log in']");
    private By closeButton = By.xpath("//div[@id='logInModal']//button[text()='Close']");
    private By modalTitle = By.xpath("//h5[text()='Log in']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openLoginModal() {
        clickLoginLink();
        waitForElement(loginModal);
    }

    public void enterUsername(String username) {
        enterText(usernameField, username);
    }

    public void enterPassword(String password) {
        enterText(passwordField, password);
    }

    public void clickLoginButton() {
        clickElement(loginButton);
        try {
            Thread.sleep(1000); // Wait for login to process
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void closeLoginModal() {
        clickElement(closeButton);
    }

    public boolean isLoginModalDisplayed() {
        return isElementDisplayed(loginModal);
    }

    public void login(String username, String password) {
        openLoginModal();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public String getLoginAlertMessage() {
        return getAlertText();
    }

    public void acceptLoginAlert() {
        acceptAlert();
    }

    public boolean isModalTitleDisplayed() {
        return isElementDisplayed(modalTitle);
    }
}