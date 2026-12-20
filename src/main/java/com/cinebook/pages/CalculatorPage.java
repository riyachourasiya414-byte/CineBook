package com.cinebook.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

/**
 * Ticket Price Calculator page.
 */
public class CalculatorPage extends BasePage {

    private By standardSeat = By.cssSelector("input[name='calcSeat'][value='standard']");
    private By premiumSeat = By.cssSelector("input[name='calcSeat'][value='premium']");
    private By ticketsField = By.id("calcTickets");
    private By priceField = By.id("calcPrice");
    private By calculateButton = By.cssSelector("#ticketForm button[type='submit']");
    private By totalPrice = By.id("resTotalPrice");
    private By bookingFee = By.id("resBookingFee");

    public CalculatorPage(WebDriver driver) {
        super(driver);
    }

    public boolean isStandardSelected() {
        return driver.findElement(standardSeat).isSelected();
    }

    public boolean isPremiumSelected() {
        return driver.findElement(premiumSeat).isSelected();
    }

    public void selectPremium() {
        click(premiumSeat);
    }

    // CTRL+A selects the old text, BACK_SPACE deletes it, then the new value is typed
    public void replaceTicketsUsingKeys(String tickets) {
        find(ticketsField).sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE, tickets);
    }

    public String getTicketsValue() {
        return getValue(ticketsField);
    }

    public void clickCalculate() {
        click(calculateButton);
    }

    public void pressEnterInPriceField() {
        find(priceField).sendKeys(Keys.ENTER);
    }

    public String getTotalPrice() {
        return getText(totalPrice);
    }

    public String getBookingFee() {
        return getText(bookingFee);
    }
}
