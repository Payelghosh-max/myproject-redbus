package tests;

import base.BaseClass;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.*;

import utilities.AllureUtil;

public class SeatSelectionTest extends BaseClass {

    @Test
    public void seatSelectionTest() {

        HomePage home =
                new HomePage(driver);

        home.enterSource("Kolkata");

        home.enterDestination("Digha");

        home.selectDate();

        home.clickSearch();

        SearchResultPage result =
                new SearchResultPage(driver);

        result.clickViewSeats();

        SeatSelectionPage seatPage =
                new SeatSelectionPage(driver);

        seatPage.selectLowestFareSeats();

        Assert.assertEquals(
                seatPage.selectedSeatCount(),
                2);

        Assert.assertFalse(
                seatPage.getFare().isEmpty());

        AllureUtil.attachScreenshot(driver);
    }
}