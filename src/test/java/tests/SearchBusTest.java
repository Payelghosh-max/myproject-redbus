package tests;

import org.apache.logging.log4j.core.util.Assert;
import org.junit.jupiter.api.Test;

import base.BaseClass;
import pages.HomePage;
import pages.SearchResultPage;
import utilities.AllureUtil;

public class SearchBusTest extends BaseClass {

    @Test
    public void searchBusTest() {

        HomePage home =
                new HomePage(driver);

        home.enterSource("Kolkata");

        home.enterDestination("Digha");

        home.selectDate();

        home.clickSearch();

        SearchResultPage result =
                new SearchResultPage(driver);

        Assert.assertTrue(
                result.verifyBusListDisplayed());

        Assert.assertTrue(
                result.getRouteText()
                        .contains("Kolkata"));

        Assert.assertTrue(
                result.getRouteText()
                        .contains("Digha"));

        AllureUtil.attachScreenshot(driver);
    }
}