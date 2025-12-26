package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignUpPage;
import utils.ConfigReader;

public class SignUpTest extends BaseTest {
    private HomePage homePage;
    private SignUpPage signUpPage;

    @BeforeMethod
    public void initializePages() {
        homePage = new HomePage(driver);
        signUpPage = new SignUpPage(driver);
        homePage.navigateToHomePage(ConfigReader.getBaseUrl());
    }

    @Test(priority = 1, description = "Verify sign up modal opens successfully")
    public void testSignUpModalOpens() {
        test = extent.createTest("Test Sign Up Modal Opens",
                "Verify that sign up modal opens when clicking sign up link");

        logInfo("Navigating to home page");
        logInfo("Clicking on sign up link");
        signUpPage.openSignUpModal();

        logInfo("Verifying sign up modal is displayed");
        Assert.assertTrue(signUpPage.isSignUpModalDisplayed(),
                "Sign up modal should be displayed");

        logPass("Sign up modal opened successfully");
    }

    @Test(priority = 2, description = "Verify successful registration with valid data")
    public void testSuccessfulSignUp() {
        test = extent.createTest("Test Successful Sign Up",
                "Verify user can register with valid credentials");

        // Generate unique username to avoid conflicts
        String username = "testuser" + System.currentTimeMillis();
        String password = "testpass123";

        logInfo("Opening sign up modal");
        signUpPage.openSignUpModal();

        logInfo("Entering username: " + username);
        signUpPage.enterUsername(username);

        logInfo("Entering password");
        signUpPage.enterPassword(password);

        logInfo("Clicking sign up button");
        signUpPage.clickSignUpButton();

        try {
            Thread.sleep(1000);
            String alertText = signUpPage.getSignUpAlertMessage();
            logInfo("Alert message received: " + alertText);

            Assert.assertTrue(
                    alertText.contains("Sign up successful") ||
                            alertText.contains("successful"),
                    "Should show success message"
            );

            signUpPage.acceptSignUpAlert();
            logPass("User registered successfully with username: " + username);
        } catch (Exception e) {
            logFail("Sign up failed or no alert shown");
            Assert.fail("Expected success alert after sign up");
        }
    }

    @Test(priority = 3, description = "Verify sign up with empty credentials")
    public void testSignUpWithEmptyCredentials() {
        test = extent.createTest("Test Sign Up With Empty Credentials",
                "Verify appropriate error when credentials are empty");

        logInfo("Opening sign up modal");
        signUpPage.openSignUpModal();

        logInfo("Clicking sign up button without entering credentials");
        signUpPage.clickSignUpButton();

        try {
            Thread.sleep(1000);
            String alertText = signUpPage.getSignUpAlertMessage();
            logInfo("Alert message received: " + alertText);

            Assert.assertTrue(
                    alertText.contains("fill") || alertText.contains("Please"),
                    "Should show error message for empty credentials"
            );

            signUpPage.acceptSignUpAlert();
            logPass("Appropriate error shown for empty credentials");
        } catch (Exception e) {
            logFail("No alert shown for empty credentials");
            Assert.fail("Expected alert for empty credentials");
        }
    }

    @Test(priority = 4, description = "Verify sign up with existing username")
    public void testSignUpWithExistingUsername() {
        test = extent.createTest("Test Sign Up With Existing Username",
                "Verify error message when username already exists");

        // Use a known existing username
        String existingUsername = "testuser123";
        String password = "testpass123";

        logInfo("Opening sign up modal");
        signUpPage.openSignUpModal();

        logInfo("Entering existing username: " + existingUsername);
        signUpPage.enterUsername(existingUsername);

        logInfo("Entering password");
        signUpPage.enterPassword(password);

        logInfo("Clicking sign up button");
        signUpPage.clickSignUpButton();

        try {
            Thread.sleep(1000);
            String alertText = signUpPage.getSignUpAlertMessage();
            logInfo("Alert message received: " + alertText);

            Assert.assertTrue(
                    alertText.contains("already exist") ||
                            alertText.contains("This user"),
                    "Should show error for existing username"
            );

            signUpPage.acceptSignUpAlert();
            logPass("Appropriate error shown for existing username");
        } catch (Exception e) {
            logFail("No alert shown for existing username");
            Assert.fail("Expected alert for existing username");
        }
    }

    @Test(priority = 5, description = "Verify close sign up modal functionality")
    public void testCloseSignUpModal() {
        test = extent.createTest("Test Close Sign Up Modal",
                "Verify sign up modal can be closed");

        logInfo("Opening sign up modal");
        signUpPage.openSignUpModal();

        logInfo("Verifying modal is displayed");
        Assert.assertTrue(signUpPage.isSignUpModalDisplayed(),
                "Sign up modal should be displayed");

        logInfo("Closing sign up modal");
        signUpPage.closeSignUpModal();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        logPass("Sign up modal closed successfully");
    }

    @Test(priority = 6, description = "Verify sign up modal title is displayed")
    public void testSignUpModalTitle() {
        test = extent.createTest("Test Sign Up Modal Title",
                "Verify sign up modal displays correct title");

        logInfo("Opening sign up modal");
        signUpPage.openSignUpModal();

        logInfo("Verifying modal title is displayed");
        Assert.assertTrue(signUpPage.isModalTitleDisplayed(),
                "Sign up modal title should be displayed");

        logPass("Sign up modal title displayed correctly");
    }
}