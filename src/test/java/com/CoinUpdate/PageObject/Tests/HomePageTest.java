package com.CoinUpdate.PageObject.Tests;

import com.CoinUpdate.PageObject.Templates.HomePage;
import framework.test.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class HomePageTest extends BaseTest {

    public HomePageTest() throws IOException {
        super();
    }

    @Test(priority = 0)
    public void verifyHomePageOpened() {
        logger.info("========== STARTING HOMEPAGE CONTENT TEST ==========");
        HomePage homePage = new HomePage();
        Assert.assertTrue(
                homePage.isPageOpened(),
                "Home Page was not opened successfully"
        );
    }

    @Test(priority = 1)
    public void verifyHomePageHeaderTexts() {
        HomePage homePage = new HomePage();
        homePage.verifyHeaderTexts();
    }

    @Test(priority = 2)
    public void verifyHomePageWidgets() {
        HomePage homePage = new HomePage();
        homePage.verifyWidgets();
    }

    @Test(priority = 3)
    public void verifyFeaturedMediaText() {
        HomePage homePage = new HomePage();
        homePage.verifyFeaturedText();
    }

    @Test(priority = 4)
    public void verifyFeaturedMediaImages() {
        HomePage homePage = new HomePage();
        homePage.verifyFeaturedImages();
    }

    @Test(priority = 6)
    public void verifySocialMediaSection() throws InterruptedException {
        HomePage homePage = new HomePage();
        homePage.verifySocialSection();
    }

    @Test(priority = 7)
    public void verifyStatsSection() throws InterruptedException {
        HomePage homePage = new HomePage();
        homePage.verifyStatisticsSection();
    }

    @Test(priority = 8)
    public void verifyEditorialSection() throws InterruptedException {
        HomePage homePage = new HomePage();
        homePage.verifyEditorialSection();
    }

    @Test(priority = 9)
    public void verifyPressReleaseSection() throws InterruptedException {
        HomePage homePage = new HomePage();
        homePage.verifyPressReleaseSection();
    }

    @Test(priority = 10)
    public void verifyTrustTheExpertsSection() throws InterruptedException {
        HomePage homePage = new HomePage();
        homePage.verifyTrustTheExpertsSection();
        logger.info("========== FINISHING HOMEPAGE CONTENT TEST ==========");
    }
}