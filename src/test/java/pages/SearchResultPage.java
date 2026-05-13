package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

import java.util.List;

public class SearchResultPage {

    WebDriver driver;

    public SearchResultPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "bus-items")
    List<WebElement> buses;

    @FindBy(className = "route")
    WebElement route;

    public boolean verifyBusListDisplayed() {

        return buses.size() > 0;
    }

    public String getRouteText() {

        return route.getText();
    }

    public void clickViewSeats() {

        driver.findElement(
                By.xpath("(//div[text()='View Seats'])[1]"))
                .click();
    }
}