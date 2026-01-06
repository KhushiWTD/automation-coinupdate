package com.CoinUpdate.PageObject.Templates;

import com.CoinUpdate.PageObject.Pages.StandardPage;
import framework.elements.Button;
import framework.elements.Image;
import framework.elements.Label;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.io.UnsupportedEncodingException;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class AuthorPage extends StandardPage {

    private static String AUTHOR_PAGE_LINK = "/autor/christian/";

    private static final Label PAGE_AUTHOR_TITLE = new Label(By.xpath("//div[contains(@class,'flex-column')]//h3[contains(@class,'mb-0')]"), "Author Header");
    private static final Image AUTHOR_IMAGE = new Image(By.xpath("//main//section//figure//picture//img"), "Author image");
    private static final Button AUTHOR_TWITTER = new Button(By.xpath("//ul[contains(@class,'social-links')]//a[contains(@class,'social-twitter')]"), "Author Twitter button");
    private static final Label AUTHOR_NAME = new Label(By.xpath("//div[contains(@class,'d-flex') and contains(@class,'flex-column')]//h3"), "Author Name");
    private static final Label AUTHOR_DESCRIPTION = new Label(By.xpath("//main//section[contains(@class,'')]//div//p[position()=2]"), "Author Description");

    public AuthorPage() {
        super();
    };

    @Step("Open Author page")
    public static String getAuthorPageLink() {
        return AUTHOR_PAGE_LINK;
    }

    @Step("Verifying Author blocks")
    public static void verifyAuthorBlockIsDisplayed() throws UnsupportedEncodingException {
        assertTrue(PAGE_AUTHOR_TITLE.isPresent(),"author title is present");
        System.out.println("Author Title: " + PAGE_AUTHOR_TITLE);
        assertTrue(AUTHOR_NAME.isPresent(),"author name is present");
        System.out.println("Author Name: " + AUTHOR_NAME);
        assertTrue(AUTHOR_IMAGE.isImageLoaded(), "Images is loaded");
        System.out.println("Author Image: " + AUTHOR_IMAGE);
        assertTrue(AUTHOR_DESCRIPTION.isPresent(),"descriptions is present");
        System.out.println("Author Description: " + AUTHOR_DESCRIPTION);
        assertTrue(AUTHOR_TWITTER.isPresent(),"Twitter is present");
        System.out.println("Author Twitter: " + AUTHOR_TWITTER);
    }

    @Step("Verifying Authors block data")
    public static void verifyAuthorBlockData(String name) {
        assertTrue(PAGE_AUTHOR_TITLE.getText().contains("Christian Becker"), "author title is present");
        assertTrue(PAGE_AUTHOR_TITLE.getText().contains(name), "author title is present");
        assertEquals(name, AUTHOR_NAME.getText(), "author name is present");
        assertTrue(AUTHOR_TWITTER.isPresent(),"Twitter is present");
    }

    @Step("Verifying X button")
    public static void verifyXButtonPresentOnAuthorPage() {
        assertTrue(AUTHOR_TWITTER.isPresent(),"Twitter is present");
        String activeTabTexts = AUTHOR_TWITTER.getText();
        System.out.println("Active tab text: " + activeTabTexts);
    }
}