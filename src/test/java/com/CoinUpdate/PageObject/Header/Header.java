package com.CoinUpdate.PageObject.Header;

import framework.elements.Label;
import framework.logger.Logger;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.io.IOException;

import static framework.browser.Browser.scrollToBottom;

public class Header {
    private static final Logger logger;

    static {
        try {
            logger = Logger.getInstance();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    Logo logo = new Logo();
    NavigationMenu navigationMenu = new NavigationMenu();

    private final Label header = new Label(By.xpath("//header//div"), "Header");

    @Step("Verifying Header is present")
    public void verifyHeaderExist(){
        header.assertElementIsPresent();
    }

    @Step("Navigating 'Home' page via clicking CU logo...")
    public void navigateHomeThroughLogo() {
        logger.info("Navigating 'Home' page via clicking CU logo...");
        logo.navigateHomeThroughLogo();
    }

    @Step("Verifying Header is present")
    public void verifyHeaderExistAfterScrolling(){
        scrollToBottom();
        header.assertElementIsPresent();
    }

    public void checkMenu(){
        navigationMenu.veryfyElementsInMenu();
    }
}
