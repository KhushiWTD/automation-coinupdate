package com.CoinUpdate.PageObject.Templates;

import framework.elements.Label;
import framework.form.BasePage;
import framework.logger.Logger;
import framework.browser.Browser;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.util.List;

import static framework.browser.Browser.getDriver;

public class HomePage extends BasePage {

    private static final Logger logger;

    static {
        try {
            logger = Logger.getInstance();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static final String PAGE_LOCATOR = "//body[contains(@class,'page-template-homepage')]";

    public HomePage() {
        super(By.xpath(PAGE_LOCATOR), Browser.getTitle());
    }

    private static final By HEADER_TEXT_ONE = By.xpath("//span[@class='text-green fw-600']");
    private static final By HEADER_TEXT_TWO = By.xpath("//section//h1");
    private static final By HEADER_TEXT_THREE = By.xpath("(//section//p)[1]");
    private static final By WIDGET_ITEMS = By.xpath("//div[@class='hub-widget-wrapper hub-widget-wrapper-with-link']");
    private static final By WIDGET_IMAGES = By.xpath("//section[1]//ul//div/div/div//a[1]");
    private static final By WIDGET_TEXTS = By.xpath("//a[@class='hub-widget-title']");
    private static final By FEATURED_TEXT_SECTION = By.xpath("//span[@class='logo-text text-gray text-center']");
    private static final By FEATURED_IMAGES = By.xpath("//img[@class='brandlogo-dark']");
    // Main-Featured Article Locators
    private static final By MAIN_FEATURED_SECTION = By.xpath("//div[@class='row mobile-gap-16 crypto-latest-feature-img']");
    private static final By MAIN_IMAGE = By.xpath("//img[@alt='XRP im Fokus: Warum ETFs trotz Kursflaute massiv gehandelt werden']");
    private static final By MAIN_TITLE = By.xpath("//h2[@class='mb-0']/a");
    private static final By MAIN_AUTHOR = By.xpath("//div[@class='row mobile-gap-24']//div[@class='author-detail']/span");
    private static final By MAIN_BUTTON = By.xpath("//a[@class='btn btn-green mobile-full']");
    private static final By MAIN_CATEGORY = By.xpath("//span[@class='badge badge-green']");
    private static final By MAIN_AUTHOR_IMAGE = By.xpath("//i[@class='author-img']");
    private static final By MAIN_SUMMARY = By.xpath(".//div[contains(@class,'news')]//p");
    // Secondary News Grid Locators
    private static final By SECONDARY_GRID_SECTION = By.xpath("//div[@class='row mt-14']");
    private static final By SECONDARY_ARTICLES = By.xpath("//div[@class='col-12 col-md-4 news-third-cell']");
    // Sidebar Locators
    private static final By SIDEBAR_SECTION = By.xpath("//div[@class='side-news-content']");
    private final By SOCIAL_CARDS = By.xpath("//div[@class='col-12 col-md-6 col-lg-4']");
    private final By STATS_CARDS = By.xpath("//div[@class='col-12 col-md-4']");
    private final By STATS_NUMBERS = By.xpath("//p[@class='mb-0 counter-number-wp counted']");
    private final By STATS_TEXTS = By.xpath("//p[@class='mb-0 post-fix-number']");
    private final By EDITORIAL_TITLE = By.xpath("//h2[@class='mb-0' and contains(normalize-space(.),'Redaktion')]");
    private final By EDITORIAL_TABS = By.xpath("//li[contains(@class,'nav-item')]");
    private final By EDITORIAL_CARDS = By.xpath("//div[@role='tabpanel']");
    private final By SLIDER_CARDS = By.xpath("//div[@class='press-article']");
    private final By SECTION_CONTAINER = By.xpath("//div[@class='vertrauen-in']");
    private final By SUB_TEXT = By.xpath("//span[@class='text-dark-green']");
    private final By MAIN_TEXT = By.xpath("//h2[@class='mb-0 text-green']");
    private final By DESCRIPTION_TEXT = By.xpath("//p[contains(normalize-space(),'CoinUpdate berichtet über Bitcoin')]");
    private final By READ_MORE_LINK = By.xpath(".//a[@class='readmore-link']");
    private final By STAT_CARDS = By.xpath("//div[@class='col-12 col-md-6 mb-3']");
    private final By STAT_NUMBERS = By.xpath("//p[@class='mb-0 text-green number']");
    private final By STAT_TEXTS = By.xpath("//p[@class='mb-0 text-green sub-title']");
    //labels
    private final Label Slider_Title = new Label(By.xpath("//div[@class='mb-0 text-break text-wrap press-section-h2']"), "Slider Section Title");
    private final Label Social_Title = new Label(By.xpath("//h2[@class='text-center folge-title']"), "Social Section Title");
    private final Label STATS_TITLE = new Label(By.xpath("//h2[@class='text-center coinupdate-title']"), "Social Section Title");
    private final Label headerTextOne = new Label(HEADER_TEXT_ONE, "Header Text One");
    private final Label headerTextTwo = new Label(HEADER_TEXT_TWO, "Header Text Two");
    private final Label headerTextThree = new Label(HEADER_TEXT_THREE, "Header Text Three");
    private final Label featuredText = new Label(FEATURED_TEXT_SECTION, "Featured Media Text");
    private final Label mainFeaturedLabel = new Label(MAIN_FEATURED_SECTION, "Main Featured Section");
    private final Label secondaryGridLabel = new Label(SECONDARY_GRID_SECTION, "Secondary News Grid");
    private final Label sidebarLabel = new Label(SIDEBAR_SECTION, "Sidebar Section");

    @Step("Verifying Home Page Opened")
    public boolean isPageOpened() {
        return headerTextOne.isDisplayed();
    }

    @Step("Verify header texts")
    public void verifyHeaderTexts() {
        logText(headerTextOne, "Header Text One");
        logText(headerTextTwo, "Header Text Two");
        logText(headerTextThree, "Header Text Three");
    }

    @Step("Verify widget section")
    public void verifyWidgets() {
        List<WebElement> widgets = getDriver().findElements(WIDGET_ITEMS);
        List<WebElement> widgetImages = getDriver().findElements(WIDGET_IMAGES);
        List<WebElement> widgetTexts = getDriver().findElements(WIDGET_TEXTS);
        logger.info("Total widgets found: " + widgets.size());
        logger.info("Total widget images found: " + widgetImages.size());
        logger.info("Total widget texts found: " + widgetTexts.size());
        for (int i = 0; i < widgets.size(); i++) {
            WebElement widget = widgets.get(i);
            logger.info("Widget index: " + i);
            logger.info("Displayed: " + widget.isDisplayed());
            logger.info("Clickable: " + isClickable(widget));
        }
    }

    @Step("Verify featured media text")
    public void verifyFeaturedText() {
        if (featuredText.isDisplayed()) {
            logger.info("Featured media text displayed: " + featuredText.getText().trim());
        } else {
            logger.warn("Featured media text not displayed");
        }
    }

    @Step("Verify featured images")
    public void verifyFeaturedImages() {
        List<WebElement> images = getDriver().findElements(FEATURED_IMAGES);
        logger.info("Total featured images found: " + images.size());
        for (int i = 0; i < images.size(); i++) {
            WebElement image = images.get(i);
            logger.info("Image index: " + i);
            logger.info("Displayed: " + image.isDisplayed());
            logger.info("Clickable: " + isClickable(image));
        }
    }

    @Step("Verify Social Section")
    public void verifySocialSection() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("window.scrollBy(0, 1300)");
        Thread.sleep(2000);
        SoftAssert softAssert = new SoftAssert();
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
        softAssert.assertAll();
    }

    @Step("Verify Statistics Section")
    public void verifyStatisticsSection() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("window.scrollBy(0, 1500)");
        Thread.sleep(2000);
        logger.info("Verifying Statistics Section...");
        SoftAssert softAssert = new SoftAssert();
        //Stat title
        logger.info("Verifying Stats section title...");
        softAssert.assertTrue(STATS_TITLE.isDisplayed(), "Stats title not displayed");
        logger.info("Stats title text: " + STATS_TITLE.getText());
        List<WebElement> cards = getDriver().findElements(STATS_CARDS);
        List<WebElement> numbers = getDriver().findElements(STATS_NUMBERS);
        List<WebElement> texts = getDriver().findElements(STATS_TEXTS);
        // Cards count
        logger.info("Total stats cards found: " + cards.size());
        int count = Math.min(numbers.size(), texts.size());
        for (int i = 0; i < count; i++) {
            String number = numbers.get(i)
                    .getText()
                    .replaceAll("\\s+", " ")
                    .trim();
            String text = texts.get(i)
                    .getText()
                    .replaceAll("\\s+", " ")
                    .trim();
            logger.info("Card " + (i + 1) + " → Number: " + number + " | Text: " + text);
        }
    }

    @Step("Verify Editorial Section")
    public void verifyEditorialSection() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("window.scrollBy(0, 2000)");
        Thread.sleep(2000);
        SoftAssert softAssert = new SoftAssert();
        // Section title
        WebElement title = getDriver().findElement(EDITORIAL_TITLE);
        logger.info("Editorial section title displayed: " + title.getText());
        softAssert.assertTrue(title.isDisplayed(), "Editorial section title not visible");
        // Tabs
        List<WebElement> tabs = getDriver().findElements(EDITORIAL_TABS);
        logger.info("Total editorial tabs found: " + tabs.size());
        softAssert.assertTrue(tabs.size() > 0, "No editorial tabs found");
        // Iterate tabs
        for (int i = 0; i < tabs.size(); i++) {
            WebElement tab = tabs.get(i);
            String tabText = tab.getText().trim();
            logger.info("--------------------------------------------------");
            logger.info("Tab " + (i + 1) + " → " + tabText);
            logger.info("Clickable: " + (tab.isDisplayed() && tab.isEnabled()));
            js.executeScript("arguments[0].click();", tab);
            Thread.sleep(1500);
            // Cards after tab click
            List<WebElement> cards = getDriver().findElements(EDITORIAL_CARDS);
            logger.info("Cards found under '" + tabText + "' tab: " + cards.size());
            if (cards.size() == 0) {
                logger.warn("No cards found for tab: " + tabText);
            }
        }
        softAssert.assertAll();
    }
    @Step("Verify Press Release Section")
    public void verifyPressReleaseSection() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("window.scrollBy(0, 2300)");
        Thread.sleep(2000);
        SoftAssert softAssert = new SoftAssert();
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
    }

    @Step("Verify Trust The Experts Section")
    public void verifyTrustTheExpertsSection() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("window.scrollBy(0, 3000)");
        Thread.sleep(2000);
        SoftAssert softAssert = new SoftAssert();
        WebElement section = getDriver().findElement(SECTION_CONTAINER);
        logger.info("Trust The Experts section displayed: " + section.isDisplayed());
        softAssert.assertTrue(section.isDisplayed(), "Trust The Experts section not visible");
        List<WebElement> subTexts = section.findElements(SUB_TEXT);
        for (WebElement el : subTexts) {
            logger.info("Sub Text: " + el.getText().trim());
        }
        List<WebElement> mainTexts = section.findElements(MAIN_TEXT);
        for (WebElement el : mainTexts) {
            logger.info("Main Text: " + el.getText().trim());
        }
        List<WebElement> descriptions = section.findElements(DESCRIPTION_TEXT);
        for (WebElement el : descriptions) {
            logger.info("Description: " + el.getText().trim());
        }
        WebElement link = section.findElement(READ_MORE_LINK);
        String linkText = link.getText().trim();
        String href = link.getAttribute("href");
        boolean clickable = link.isDisplayed() && link.isEnabled();
        logger.info("Link Text: " + linkText);
        logger.info("Clickable: " + clickable);
        logger.info("Redirect URL: " + href);
        softAssert.assertTrue(clickable, "Read more link not clickable");
        softAssert.assertNotNull(href, "Read more link href missing");
        List<WebElement> cards = section.findElements(STAT_CARDS);
        List<WebElement> numbers = section.findElements(STAT_NUMBERS);
        List<WebElement> texts = section.findElements(STAT_TEXTS);
        logger.info("Total stat cards found: " + cards.size());
        int count = Math.min(numbers.size(), texts.size());
        for (int i = 0; i < count; i++) {
            String number = numbers.get(i).getText().replaceAll("\\s+", " ").trim();
            String text = texts.get(i).getText().replaceAll("\\s+", " ").trim();
            logger.info("Card " + (i + 1) + " → Number: " + number + " | Text: " + text);
        }
        softAssert.assertAll();
    }

    private void logText(Label label, String name) {
        if (label.isDisplayed()) {
            logger.info(name + " displayed: " + label.getText().trim());
        } else {
            logger.warn(name + " not displayed");
        }
    }
    private boolean isClickable(WebElement element) {
        try {
            return element.isDisplayed() && element.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }
}