package com.CoinUpdate.PageObject.Pages;

import com.CoinUpdate.PageObject.Header.Header;
import framework.browser.Browser;
import framework.form.BasePage;
import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.By;

import java.io.UnsupportedEncodingException;

import static com.CoinUpdate.PageObject.Header.MainMenuDropdown.checkHeaderMenuLink;
import static com.CoinUpdate.PageObject.Header.Search.useSearchInHeader;

@Getter
@SuppressWarnings("java:S1068")
public class StandardPage extends BasePage {

    private static final String PAGE_XPATH = "//a[contains(@class,'logo-link')]/img[@alt='Coin-Update']";

    public StandardPage(By pageLocator, String pageTitle) {
        super(pageLocator, pageTitle);
    }


    public StandardPage() {
        super(By.xpath(PAGE_XPATH), Browser.getTitle());

    }

    @Step("Click Logo in Header...")
    public void clickLogoInHeader() throws UnsupportedEncodingException{
        logger.info("Navigating 'Home' page via clicking logo...");
        Header Logo = new Header();
        Logo.navigateHomeThroughLogo();
    }

//    @Step("Check that Footer has logo and disclaimer")
//    public void checkLogoAndDisclaimerInFooter() throws UnsupportedEncodingException {
//        verifyLogoInFooter();
//        verifyDisclaimerInFooter();
//    }
//    @Step("Check CTA Buttons and Text")
//    public void checkCTAInFooter() throws UnsupportedEncodingException {
//        verifyCTAButtonsAndText();
//    }
//    @Step("Check Links at Footer")
//    public void checkLinksFooter() throws UnsupportedEncodingException {
//        verifyLinksInFooter();
//    }
    @Step("Check Header links")
    public void checkHeaderLinks () throws UnsupportedEncodingException{
        checkHeaderMenuLink();
    }

    @Step("Check Search in Header")
    public void checkSearchInHeader (String text) throws UnsupportedEncodingException {
        useSearchInHeader(text);
    }

}