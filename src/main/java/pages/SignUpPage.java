package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpPage extends BasePage {

    // Sign up modal locators
    private By signUpModal = By.id("signInModal");
    private By usernameField = By.id("sign-username");
    private By passwordField = By.id("sign-password");
    private By signUpButton = By.xpath("//button[text()='Sign up']");
    private By closeButton = By.xpath("//div[@id='signInModal']//button[text()='Close']");
    private By modalTitle = By.xpath("//h5[text()='Sign up']");

    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    public void openSignUpModal() {
        clickSignUpLink();
        waitForElement(signUpModal);
    }

    public void enterUsername(String username) {
        enterText(usernameField, username);
    }

    public void enterPassword(String password) {
        enterText(passwordField, password);
    }

    public void clickSignUpButton() {
        clickElement(signUpButton);
        try {
            Thread.sleep(1000); // Wait for sign up to process
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void closeSignUpModal() {
        clickElement(closeButton);
    }

    public boolean isSignUpModalDisplayed() {
        return isElementDisplayed(signUpModal);
    }

    public void signUp(String username, String password) {
        openSignUpModal();
        enterUsername(username);
        enterPassword(password);
        clickSignUpButton();
    }

    public String getSignUpAlertMessage() {
        return getAlertText();
    }

    public void acceptSignUpAlert() {
        acceptAlert();
    }

    public boolean isModalTitleDisplayed() {
        return isElementDisplayed(modalTitle);
    }
}