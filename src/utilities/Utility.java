package utilities;

import browserfactory.BaseTest;
import org.openqa.selenium.By;

    public class Utility extends BaseTest {

        // Click method
        public void clickOnElement(By by) {
            driver.findElement(by).click();
        }

        // Send text method
        public void sendTextToElements (By by, String text) {
            driver.findElement(by).sendKeys(text);
        }

        // Get text method
        public String getTextFromElement(By by) {
            return driver.findElement(by).getText();
        }

        // Count elements method
        public int countElements(By by) {
            return driver.findElements(by).size();
        }

        }


