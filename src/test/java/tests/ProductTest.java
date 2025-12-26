package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;
import utils.ConfigReader;

public class ProductTest extends BaseTest {
    private HomePage homePage;
    private ProductPage productPage;

    @BeforeMethod
    public void initializePages() {
        homePage = new HomePage(driver);
        productPage = new ProductPage(driver);
        homePage.navigateToHomePage(ConfigReader.getBaseUrl());
    }

    @Test(priority = 1, description = "Verify home page loads successfully")
    public void testHomePageLoads() {
        test = extent.createTest("Test Home Page Loads",
                "Verify that home page loads with all categories");

        logInfo("Navigating to home page: " + ConfigReader.getBaseUrl());

        logInfo("Verifying home page is loaded");
        Assert.assertTrue(homePage.isHomePageLoaded(),
                "Home page should load with all categories");

        logPass("Home page loaded successfully");
    }

    @Test(priority = 2, description = "Verify product categories are displayed")
    public void testProductCategoriesDisplayed() {
        test = extent.createTest("Test Product Categories Displayed",
                "Verify all product categories are displayed");

        logInfo("Checking if Phones category is displayed");
        homePage.selectPhonesCategory();
        Assert.assertTrue(homePage.getProductCount() > 0,
                "Products should be displayed in Phones category");
        logPass("Phones category has products");

        logInfo("Checking if Laptops category is displayed");
        homePage.selectLaptopsCategory();
        Assert.assertTrue(homePage.getProductCount() > 0,
                "Products should be displayed in Laptops category");
        logPass("Laptops category has products");

        logInfo("Checking if Monitors category is displayed");
        homePage.selectMonitorsCategory();
        Assert.assertTrue(homePage.getProductCount() > 0,
                "Products should be displayed in Monitors category");
        logPass("Monitors category has products");
    }

    @Test(priority = 3, description = "Verify product details page loads")
    public void testProductDetailsPageLoads() {
        test = extent.createTest("Test Product Details Page Loads",
                "Verify product details page loads when clicking on a product");

        logInfo("Selecting Phones category");
        homePage.selectPhonesCategory();

        logInfo("Clicking on Samsung galaxy s6 product");
        homePage.clickProduct("Samsung galaxy s6");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        logInfo("Verifying product details are loaded");
        Assert.assertTrue(productPage.isProductDetailsLoaded(),
                "Product details should be displayed");

        logPass("Product details page loaded successfully");
    }

    @Test(priority = 4, description = "Verify product details are displayed correctly")
    public void testProductDetailsDisplayed() {
        test = extent.createTest("Test Product Details Displayed",
                "Verify all product details are displayed correctly");

        logInfo("Navigating to a product");
        homePage.selectPhonesCategory();
        homePage.clickProduct("Samsung galaxy s6");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        logInfo("Verifying product name is displayed");
        String productName = productPage.getProductName();
        Assert.assertFalse(productName.isEmpty(),
                "Product name should be displayed");
        logInfo("Product name: " + productName);

        logInfo("Verifying product price is displayed");
        String productPrice = productPage.getProductPrice();
        Assert.assertFalse(productPrice.isEmpty(),
                "Product price should be displayed");
        logInfo("Product price: " + productPrice);

        logInfo("Verifying product image is displayed");
        Assert.assertTrue(productPage.isProductImageDisplayed(),
                "Product image should be displayed");

        logInfo("Verifying Add to Cart button is displayed");
        Assert.assertTrue(productPage.isAddToCartButtonDisplayed(),
                "Add to Cart button should be displayed");

        logPass("All product details displayed correctly");
    }

    @Test(priority = 5, description = "Verify add to cart functionality")
    public void testAddToCart() {
        test = extent.createTest("Test Add To Cart",
                "Verify product can be added to cart");

        logInfo("Navigating to a product");
        homePage.selectLaptopsCategory();
        homePage.clickProduct("Sony vaio i5");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        logInfo("Clicking Add to Cart button");
        productPage.clickAddToCart();

        try {
            Thread.sleep(1000);
            String alertText = productPage.getAddToCartAlertMessage();
            logInfo("Alert message received: " + alertText);

            Assert.assertTrue(
                    alertText.contains("Product added") ||
                            alertText.contains("added"),
                    "Should show success message for adding to cart"
            );

            productPage.acceptAddToCartAlert();
            logPass("Product added to cart successfully");
        } catch (Exception e) {
            logFail("No alert shown after adding to cart");
            Assert.fail("Expected alert after adding to cart");
        }
    }

    @Test(priority = 6, description = "Verify carousel is displayed on home page")
    public void testCarouselDisplayed() {
        test = extent.createTest("Test Carousel Displayed",
                "Verify image carousel is displayed on home page");

        logInfo("Checking if carousel is displayed");
        Assert.assertTrue(homePage.isCarouselDisplayed(),
                "Carousel should be displayed on home page");

        logPass("Carousel displayed successfully");
    }

    @Test(priority = 7, description = "Verify pagination functionality")
    public void testPagination() {
        test = extent.createTest("Test Pagination",
                "Verify next and previous buttons work correctly");

        logInfo("Getting initial product count");
        int initialCount = homePage.getProductCount();
        logInfo("Initial product count: " + initialCount);

        logInfo("Clicking Next button");
        homePage.clickNextButton();

        logInfo("Verifying products are still displayed");
        Assert.assertTrue(homePage.getProductCount() > 0,
                "Products should be displayed after clicking Next");

        logInfo("Clicking Previous button");
        homePage.clickPreviousButton();

        logInfo("Verifying products are displayed");
        Assert.assertTrue(homePage.getProductCount() > 0,
                "Products should be displayed after clicking Previous");

        logPass("Pagination working correctly");
    }
}