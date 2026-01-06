package com.CoinUpdate.PageObject.Footer;

import framework.elements.Image;
import framework.elements.Label;
import framework.logger.Logger;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import static framework.browser.Browser.getDriver;

public class Footer {

    private static final Logger logger;

    static {
        try {
            logger = Logger.getInstance();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private static final By FOOTER_ANCHOR_TEXT = By.xpath("//*[@id=\"nav_menu-2\"]/h2");
    private static final By FOOTER_LOGO = By.xpath("//img[@class='black']");
    private static final By FOOTER_MENU_TITLES = By.xpath("//h2[@class='widgettitle']");
    private static final By SOCIAL_SECTION_TITLE = By.xpath("//p[@class='mb-0 footer-social-title']");
    private static final By SOCIAL_ICONS = By.xpath("//a[@rel='noopener noreferrer']");
    private static final By COPYRIGHT_TEXT = By.xpath("//div[@class='copy-text']");
    private final Image footerLogo = new Image(FOOTER_LOGO, "Footer Logo");
    private final Label socialTitle = new Label(SOCIAL_SECTION_TITLE, "Social Section Title");
    private final Label copyrightText = new Label(COPYRIGHT_TEXT, "Copyright Text");

    @Step("Print footer content")
    public void printFooterContent() throws InterruptedException {

        scrollUntilFooterAnchorVisible();
        // Footer Logo
        logger.info("Checking footer logo");
        if (footerLogo.isDisplayed()) {
            logger.info("Footer logo is displayed");
        } else {
            logger.warn("Footer logo is NOT displayed");
        }

        // Footer Menu Titles
        logger.info("Printing footer menu titles");
        List<WebElement> menuTitles =
                getDriver().findElements(FOOTER_MENU_TITLES);
        if (menuTitles.isEmpty()) {
            logger.warn("No footer menu titles found");
        } else {
            menuTitles.forEach(title ->
                    logger.info("Menu Title: " + title.getText().trim()));
        }

        // Social Section Title
        logger.info("Checking social section title");
        if (socialTitle.isDisplayed()) {
            logger.info("Social Title: " + socialTitle.getText().trim());
        } else {
            logger.warn("Social section title not displayed");
        }

        // Social Icons
        logger.info("Checking social icons");
        List<WebElement> icons =
                getDriver().findElements(SOCIAL_ICONS);
        if (icons.isEmpty()) {
            logger.warn("No social icons found");
        } else {
            logger.info("Total social icons found: " + icons.size());
        }

        // Copyright
        logger.info("Checking copyright text");
        if (copyrightText.isDisplayed()) {
            logger.info(copyrightText.getText().trim());
        } else {
            logger.warn("Copyright text not found");
        }
        logger.info("Footer content printed successfully");
    }

    // SCROLL LOGIC
    private void scrollUntilFooterAnchorVisible() throws InterruptedException {
        Thread.sleep(2000);
        logger.info("Scrolling until footer anchor text 'Wer wir sind' is visible");
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(30));
        WebElement anchor = wait.until(ExpectedConditions.presenceOfElementLocated(FOOTER_ANCHOR_TEXT));
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", anchor);
        wait.until(ExpectedConditions.visibilityOf(anchor));
        logger.info("'Wer wir sind' is visible. Footer is now in view");
    }
}
