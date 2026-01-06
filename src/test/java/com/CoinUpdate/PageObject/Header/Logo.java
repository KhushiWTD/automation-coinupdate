package com.CoinUpdate.PageObject.Header;

import framework.elements.Label;
import framework.logger.Logger;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.io.IOException;

public class Logo {

    private static final Logger logger;

    static {
        try {
            logger = Logger.getInstance();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private final Label lblCULogo = new Label(By.xpath("//a[contains(@class,'logo-link')]"), "Coin-Update Logo");

    @Step("Navigating 'Home' page via clicking CU logo...")
    public void navigateHomeThroughLogo(){
        logger.info("Navigating 'Home' page via clicking CU logo...");
        lblCULogo.click();
    }
}