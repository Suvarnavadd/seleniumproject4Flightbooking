package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
public class Bookingpage {

    WebDriver driver;
    WebDriverWait wait;

    By nameField = By.id("inputName");
    By addressField = By.id("address");
    By cityField = By.id("city");
    By stateField = By.id("state");
    By zipCodeField = By.id("zipCode");
    By creditCardNumber = By.id("creditCardNumber");
    By nameOnCard = By.id("nameOnCard");
    By purchaseBtn = By.cssSelector("input[type='submit']");

    public Bookingpage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillPassengerDetails(String name, String address, String city, String state, String zip, String ccNumber, String ccName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(stateField).sendKeys(state);
        driver.findElement(zipCodeField).sendKeys(zip);
        driver.findElement(creditCardNumber).sendKeys(ccNumber);
        driver.findElement(nameOnCard).sendKeys(ccName);

        driver.findElement(purchaseBtn).click();
    }
}
