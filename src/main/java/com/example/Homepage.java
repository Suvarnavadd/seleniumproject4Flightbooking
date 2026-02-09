package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class Homepage {

    WebDriver driver;
    WebDriverWait wait;

    By fromPort = By.name("fromPort");
    By toPort = By.name("toPort");
    By findFlightsBtn = By.cssSelector("input[type='submit']");

    public Homepage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectCities(String from, String to) {
        Select fromDropdown = new Select(driver.findElement(fromPort));
        fromDropdown.selectByVisibleText(from);

        Select toDropdown = new Select(driver.findElement(toPort));
        toDropdown.selectByVisibleText(to);
    }

    public void clickFindFlights() {
        driver.findElement(findFlightsBtn).click();
    }
}
