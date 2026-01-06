package com.CoinUpdate.PageObject.Templates;

import com.CoinUpdate.PageObject.Pages.StandardPage;
import framework.browser.Browser;
import framework.elements.Button;
import framework.elements.Label;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import java.util.List;

import static framework.browser.Browser.getDriver;
import static framework.browser.Browser.getTitle;

public class Page404Template extends StandardPage {

    private String PAGE_404_LINK = "/404page/";

    private final Label Image_404 = new Label(By.xpath("//img[@class='dark-404']"), "404 Image");
    private final Label Short_Label_404 = new Label(By.xpath("//span[@class='text-green fw-600']"), "404 Short Page Title");
    private final Label Main_Label_404 = new Label(By.xpath("//section//h1"), "404 Main Page Title");
    private final Label Description_404 = new Label(By.xpath("//section[.//h1]//p"), "404 Description Text");
    private final Button Back_Button = new Button(By.xpath("//a[@class='btn black-btn']"), "Back Button");
    private final Label Slider_Title = new Label(By.xpath("//div[@class='latest-h2']"), "Slider Section Title");
    private final Label Social_Title = new Label(By.xpath("//section[.//h2][last()]//h2"), "Social Section Title");
    private final By SLIDER_CARDS = By.xpath("//div[@class='col-md-4 slick-slide']");
    private final By SOCIAL_CARDS = By.xpath("//div[@class='col-12 col-md-6 col-lg-4']");


    public Page404Template() {
        super();
    }

    @Step("Open 404 page")
    public void open404Page() {
        logger.info("Opening 404 page...");
        browser.navigate(Browser.getCurrentUrl() + PAGE_404_LINK);
    }

    @Step("Verify 404 page end-to-end")
    public void verify404PageCompletely() throws InterruptedException {

        SoftAssert softAssert = new SoftAssert();
        //Page opened
        logger.info("Verifying page is opened...");
        String title = getTitle();
        logger.info("Page title: " + title);
        softAssert.assertTrue(
                title.toLowerCase().contains("404")
                        || title.toLowerCase().contains("nicht gefunden"),
                "Page title does not indicate 404 page"
        );

        //Main title
        logger.info("Verifying main 404 title...");
        softAssert.assertTrue(Main_Label_404.isDisplayed(), "Main title not displayed");
        logger.info("Main title text: " + Main_Label_404.getText());
        softAssert.assertEquals(
                Main_Label_404.getText().trim(),
                "Oops! Seite nicht gefunden",
                "Main title text mismatch"
        );

        //Image
        logger.info("Verifying 404 image...");
        softAssert.assertTrue(Image_404.isDisplayed(), "404 image not displayed");

        // Short label
        logger.info("Verifying short label...");
        softAssert.assertTrue(Short_Label_404.isDisplayed(), "Short label not displayed");
        logger.info("Short label text: " + Short_Label_404.getText());
        softAssert.assertEquals(
                Short_Label_404.getText().trim(),
                "Oops! Seite nicht gefunden",
                "Short label text mismatch"
        );

        //Description
        logger.info("Verifying description...");
        softAssert.assertTrue(Description_404.isDisplayed(), "Description not displayed");
        logger.info("Description text: " + Description_404.getText());
        softAssert.assertTrue(
                Description_404.getText().contains("existiert nicht mehr")
                        || Description_404.getText().contains("verschoben"),
                "Description text incorrect"
        );

        //Back button
        logger.info("Verifying Back button...");
        softAssert.assertTrue(Back_Button.isPresent(), "Back button not present");
        logger.info("Back button text: " + Back_Button.getText());

        //Slider title
        logger.info("Verifying slider section title...");
        softAssert.assertTrue(Slider_Title.isDisplayed(), "Slider title not displayed");
        logger.info("Slider title text: " + Slider_Title.getText());

        //Slider cards count
        logger.info("Verifying slider cards...");
        List<WebElement> sliderCards = getDriver().findElements(SLIDER_CARDS);
        logger.info("Total slider cards found: " + sliderCards.size());
        softAssert.assertTrue(
                sliderCards.size() > 0,
                "No slider cards found"
        );

        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("window.scrollBy(0, 300)");
        Thread.sleep(2000);
        //Social title
        logger.info("Verifying social section title...");
        softAssert.assertTrue(Social_Title.isDisplayed(), "Social title not displayed");
        logger.info("Social title text: " + Social_Title.getText());
        //Social cards count
        logger.info("Verifying social cards and their links...");
        List<WebElement> socialCards = getDriver().findElements(SOCIAL_CARDS);
        logger.info("Total social cards found: " + socialCards.size());
        for (int i = 0; i < socialCards.size(); i++) {
            WebElement card = socialCards.get(i);
            logger.info("--------------------------------------------------");
            logger.info("Card " + (i + 1));
            // 🔑 Find link INSIDE the card
            WebElement link = card.findElement(By.tagName("a"));
            String linkText = link.getText().trim();
            String href = link.getAttribute("href");
            boolean clickable = link.isDisplayed() && link.isEnabled();
            logger.info("Link Text/Title: " + linkText);
            logger.info("Clickable: " + clickable);
            logger.info("Redirect URL: " + href);
            softAssert.assertTrue(clickable, "Link not clickable in Card " + (i + 1));
            softAssert.assertNotNull(href, "Href missing in Card " + (i + 1));
        }

        //Final assert
        softAssert.assertAll();
    }
}