package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
public class Flightspage {

    WebDriver driver;
    WebDriverWait wait;

    By chooseFlightBtn = By.cssSelector("input[type='submit']");

    public Flightspage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void chooseFirstFlight() {
        wait.until(ExpectedConditions.elementToBeClickable(chooseFlightBtn)).click();
    }
}
