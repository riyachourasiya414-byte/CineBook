package com.cinebook.tests;

import com.cinebook.base.BaseTest;
import com.cinebook.config.TestConfig;
import com.cinebook.pages.CalculatorPage;
import com.cinebook.pages.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Radio buttons (on the calculator page) and checkboxes (on checkbox-demo.html).
 * The calculator has only radio buttons, so the checkbox test uses a small extra page
 * that is served by the same local demo site.
 */
public class CheckboxAndRadioTest extends BaseTest {

    @Test
    public void testRadioButtons() throws InterruptedException {
        new HomePage(driver).clickMenu("#calculator");
        CalculatorPage calculator = new CalculatorPage(driver);

        Assert.assertTrue(calculator.isStandardSelected(), "Standard seat is selected by default");
        Assert.assertFalse(calculator.isPremiumSelected());

        String oldPrice = calculator.getTotalPrice();
        calculator.selectPremium();
        Assert.assertTrue(calculator.isPremiumSelected(), "Premium should be selected");
        Assert.assertFalse(calculator.isStandardSelected(), "Standard should be deselected");

        calculator.clickCalculate();
        Assert.assertNotEquals(calculator.getTotalPrice(), oldPrice, "Premium seats cost more");
        Thread.sleep(1000);
    }

    @Test
    public void testCheckboxes() throws InterruptedException {
        driver.get(TestConfig.getBaseUrl() + "/checkbox-demo.html");

        WebElement popcorn = driver.findElement(By.id("chkPopcorn"));
        WebElement insurance = driver.findElement(By.id("chkInsurance"));
        WebElement parking = driver.findElement(By.id("chkParking"));
        WebElement recliner = driver.findElement(By.id("chkDisabledOption"));

        // Starting state
        Assert.assertFalse(popcorn.isSelected());
        Assert.assertTrue(insurance.isSelected());
        Assert.assertFalse(recliner.isEnabled(), "Recliner seat should be disabled");

        // Tick two boxes and untick one
        popcorn.click();
        parking.click();
        insurance.click();
        Thread.sleep(1000);

        Assert.assertTrue(popcorn.isSelected());
        Assert.assertTrue(parking.isSelected());
        Assert.assertFalse(insurance.isSelected());
        Assert.assertEquals(driver.findElement(By.id("summary")).getText(), "Selected: Popcorn Combo, Parking Pass");
    }
}
