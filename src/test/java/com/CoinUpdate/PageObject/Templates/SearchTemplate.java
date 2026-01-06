package com.CoinUpdate.PageObject.Templates;

import com.CoinUpdate.PageObject.Pages.StandardPage;
import framework.elements.Label;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static org.testng.Assert.assertTrue;

public class SearchTemplate extends StandardPage {

    private static final Label ACTIVE_SEARCH_TAB = new Label(By.xpath("//ul[@id='searchTabs']//button[contains(@class,'active')]"), "Active Search Tab");
    private static final Label PAGE_TITLE_TEXT = new Label(ACTIVE_SEARCH_TAB.getLocator(), "Page title");

    public SearchTemplate() {
        super();
    }

    @Step("Verify search page is opened")
    public static void verifySearchPageIsOpened(String test) {

        String activeTabText = ACTIVE_SEARCH_TAB.getText();
        System.out.println("Active tab text: " + activeTabText);
        assertTrue(
                ACTIVE_SEARCH_TAB.isDisplayed(),
                "Search page isn't opened"
        );
        assertTrue(
                activeTabText.toLowerCase().contains("all"),
                "All Results tab is not active"
        );
    }
}
