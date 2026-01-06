package com.CoinUpdate.PageObject.Tests;

import framework.browser.Browser;
import framework.test.BaseTest;
import org.testng.annotations.Test;

import java.io.IOException;

import static com.CoinUpdate.PageObject.Templates.AuthorPage.*;

public class AuthorTest extends BaseTest {

    public AuthorTest() throws IOException {
    }

    @Test()
    void verifyThatAuthorPageIsOpenedAndLooksAsExpected() throws IOException {
        browser.navigate(Browser.getCurrentUrl() + getAuthorPageLink(), true);
        verifyAuthorBlockIsDisplayed();
        verifyAuthorBlockData("Christian Becker");
        verifyXButtonPresentOnAuthorPage();
    }
}