package com.CoinUpdate.PageObject.Header;

import framework.elements.Button;
import framework.elements.TextBox;
import framework.logger.Logger;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.io.IOException;
import java.io.UnsupportedEncodingException;

public class Search {
    private static final Logger logger;

    static {
        try {
            logger = Logger.getInstance();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static final Button SEARCH_DROPDOWN_BUTTON = new Button(new By.ByXPath("//button[@type='button' and contains(@class,'light-search')]"), "Search button");
    private static final TextBox SEARCH_FIELD = new TextBox(By.xpath("//input[@type='text' and contains(@class,'searchKeyword')]"),"Search Field");
    private static final Button SEARCH_BUTTON = new Button(By.xpath("//button[contains(@class,'searchResultsBtn')]"), "Search Button");

    private static void openSearch () throws UnsupportedEncodingException {
        SEARCH_DROPDOWN_BUTTON.getElement().click();
    }

    private static void typeTextInSearchField (String text) throws UnsupportedEncodingException {
        SEARCH_FIELD.getElement().sendKeys(text);
    }

    private static void clickSearch () throws UnsupportedEncodingException {
        SEARCH_BUTTON.getElement().getLocation();
        SEARCH_BUTTON.getElement().click();
    }

    @Step("Open Search Page...")
    public static void useSearchInHeader(String text) throws UnsupportedEncodingException {
        openSearch();
        typeTextInSearchField(text);
        clickSearch();
    }
}