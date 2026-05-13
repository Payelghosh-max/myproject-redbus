package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;

import java.util.*;

public class SeatSelectionPage {

    WebDriver driver;

    public SeatSelectionPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public void selectLowestFareSeats() {

        List<WebElement> seats =
                driver.findElements(
                        By.xpath("//div[contains(@class,'available')]"));

        seats.get(0).click();

        seats.get(1).click();
    }

    public int selectedSeatCount() {

        List<WebElement> selectedSeats =
                driver.findElements(
                        By.xpath("//div[contains(@class,'selected')]"));

        return selectedSeats.size();
    }

    public String getFare() {

        return driver.findElement(
                By.xpath("//span[contains(@class,'fare')]"))
                .getText();
    }
}