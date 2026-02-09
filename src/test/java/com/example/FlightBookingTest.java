package com.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FlightBookingTest {

    WebDriver driver;
    Homepage homepage;
    Flightspage flightspage;
    Bookingpage bookingpage;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*"); // add this
        driver = new ChromeDriver(options);

        driver.get("https://blazedemo.com/");
        try { Thread.sleep(6000); } catch (InterruptedException e) { e.printStackTrace(); }

        homepage = new Homepage(driver);
        flightspage = new Flightspage(driver);
        bookingpage = new Bookingpage(driver);
    }

    @Test
    public void bookFlightTest() {
        // 1️⃣ Select cities and search flights
        homepage.selectCities("Boston", "New York");
        try { Thread.sleep(6000); } catch (InterruptedException e) { e.printStackTrace(); }
        homepage.clickFindFlights();

        // 2️⃣ Choose first flight
        flightspage.chooseFirstFlight();
        try { Thread.sleep(6000); } catch (InterruptedException e) { e.printStackTrace(); }

        // 3️⃣ Fill passenger details
        bookingpage.fillPassengerDetails(
            "John Doe",
            "123 Street",
            "Boston",
            "MA",
            "02118",
            "1234567890123456",
            "John Doe"
            
        );

        System.out.println("Flight booking process completed successfully!");
    }
        
    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
