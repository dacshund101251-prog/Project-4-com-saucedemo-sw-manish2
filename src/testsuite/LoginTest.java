package testsuite;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import utilities.Utility;


    public class LoginTest extends Utility {

        String baseUrl = "https://www.saucedemo.com/";

        @Before
        public void setUp() {
            openBrowser(baseUrl);
        }

        @Test
        public void userShouldLoginSuccessfullyWithValidCredentials() {

            // Enter username
            sendTextToElements(By.id("user-name"), "standard_user");

            // Enter password
            sendTextToElements(By.id("password"), "secret_sauce");

            // Click Login
            clickOnElement(By.id("login-button"));

            // Verify "Products" text
            String expected = "Products";
            String actual = getTextFromElement(By.className("title"));

            Assert.assertEquals(actual, expected, "Login failed!");
        }

        @Test
        public void verifyThatSixProductsAreDisplayedOnPage() {

            // Login
            sendTextToElements(By.id("user-name"), "standard_user");
            sendTextToElements(By.id("password"), "secret_sauce");
            clickOnElement(By.id("login-button"));

            // Count number of products
            int productCount = countElements(By.className("inventory_item"));

            // Verify 6 products are displayed
            Assert.assertEquals("Six products are not displayed", 6, productCount);
        }

        @After
        public void closeBrowser() {

        }
    }

