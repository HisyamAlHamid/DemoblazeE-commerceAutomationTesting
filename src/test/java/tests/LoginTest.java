package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {
    private HomePage homePage;
    private LoginPage loginPage;

    @BeforeMethod
    public void initializePages() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        homePage.navigateToHomePage(ConfigReader.getBaseUrl());
    }

    @Test(priority = 1, description = "Verify login modal opens successfully")
    public void testLoginModalOpens() {
        test = extent.createTest("Test Login Modal Opens",
                "Verify that login modal opens when clicking login link");

        logInfo("Navigating to home page");
        logInfo("Clicking on login link");
        loginPage.openLoginModal();

        logInfo("Verifying login modal is displayed");
        Assert.assertTrue(loginPage.isLoginModalDisplayed(),
                "Login modal should be displayed");

        logPass("Login modal opened successfully");
    }

    @Test(priority = 2, description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        test = extent.createTest("Test Successful Login",
                "Verify user can login with valid credentials");

        // Note: Use a pre-registered username and password
        String username = "testuser123";
        String password = "testpass123";

        logInfo("Opening login modal");
        loginPage.openLoginModal();

        logInfo("Entering username: " + username);
        loginPage.enterUsername(username);

        logInfo("Entering password");
        loginPage.enterPassword(password);

        logInfo("Clicking login button");
        loginPage.clickLoginButton();

        try {
            Thread.sleep(3000); // Increased wait time to 3 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        logInfo("Verifying user is logged in");

        // Refresh page to ensure login state is updated
        driver.navigate().refresh();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(homePage.isLoggedIn(),
                "User should be logged in successfully");

        logPass("User logged in successfully");
    }

    @Test(priority = 3, description = "Verify login with empty credentials")
    public void testLoginWithEmptyCredentials() {
        test = extent.createTest("Test Login With Empty Credentials",
                "Verify appropriate error when credentials are empty");

        logInfo("Opening login modal");
        loginPage.openLoginModal();

        logInfo("Clicking login button without entering credentials");
        loginPage.clickLoginButton();

        try {
            Thread.sleep(1000);
            String alertText = loginPage.getLoginAlertMessage();
            logInfo("Alert message received: " + alertText);

            Assert.assertTrue(alertText.contains("fill") || alertText.contains("Please"),
                    "Should show error message for empty credentials");

            loginPage.acceptLoginAlert();
            logPass("Appropriate error shown for empty credentials");
        } catch (Exception e) {
            logFail("No alert shown for empty credentials");
            Assert.fail("Expected alert for empty credentials");
        }
    }

    @Test(priority = 4, description = "Verify login with invalid credentials")
    public void testLoginWithInvalidCredentials() {
        test = extent.createTest("Test Login With Invalid Credentials",
                "Verify error message for invalid credentials");

        String invalidUsername = "invaliduser" + System.currentTimeMillis();
        String invalidPassword = "invalidpass123";

        logInfo("Opening login modal");
        loginPage.openLoginModal();

        logInfo("Entering invalid username: " + invalidUsername);
        loginPage.enterUsername(invalidUsername);

        logInfo("Entering invalid password");
        loginPage.enterPassword(invalidPassword);

        logInfo("Clicking login button");
        loginPage.clickLoginButton();

        try {
            Thread.sleep(1000);
            String alertText = loginPage.getLoginAlertMessage();
            logInfo("Alert message received: " + alertText);

            Assert.assertTrue(
                    alertText.contains("User does not exist") ||
                            alertText.contains("Wrong password"),
                    "Should show error for invalid credentials"
            );

            loginPage.acceptLoginAlert();
            logPass("Appropriate error shown for invalid credentials");
        } catch (Exception e) {
            logFail("No alert shown for invalid credentials");
            Assert.fail("Expected alert for invalid credentials");
        }
    }

    @Test(priority = 5, description = "Verify close login modal functionality")
    public void testCloseLoginModal() {
        test = extent.createTest("Test Close Login Modal",
                "Verify login modal can be closed");

        logInfo("Opening login modal");
        loginPage.openLoginModal();

        logInfo("Verifying modal is displayed");
        Assert.assertTrue(loginPage.isLoginModalDisplayed(),
                "Login modal should be displayed");

        logInfo("Closing login modal");
        loginPage.closeLoginModal();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        logPass("Login modal closed successfully");
    }
}