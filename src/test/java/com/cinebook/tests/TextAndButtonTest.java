package com.cinebook.tests;

import com.cinebook.base.BaseTest;
import com.cinebook.pages.ContactPage;
import com.cinebook.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Text (sendKeys, getText, getAttribute) and Button (isEnabled, click).
 */
public class TextAndButtonTest extends BaseTest {

    @Test
    public void testTextAndButton() throws InterruptedException {
        HomePage home = new HomePage(driver);
        Assert.assertFalse(home.getHeadingText().isEmpty(), "Heading should not be empty");

        home.clickMenu("#booking");
        ContactPage contact = new ContactPage(driver);
        Assert.assertTrue(contact.isSubmitEnabled(), "Submit button should be enabled");

        contact.enterName("Rahul Patil");
        contact.enterEmail("rahul.patil@example.com");
        contact.enterPhone("9876543210");
        Thread.sleep(800);

        Assert.assertEquals(contact.getNameValue(), "Rahul Patil");
        Assert.assertEquals(contact.getEmailValue(), "rahul.patil@example.com");

        contact.clickSubmit();
        Assert.assertTrue(contact.getSuccessMessage().contains("Booking Confirmed"));
        Thread.sleep(1000);
    }
}
