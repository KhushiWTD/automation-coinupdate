package com.CoinUpdate.PageObject.Tests;

import framework.test.BaseTest;
import org.testng.annotations.Test;

import java.io.IOException;
import java.io.UnsupportedEncodingException;

import static com.CoinUpdate.PageObject.Header.Search.useSearchInHeader;
import static com.CoinUpdate.PageObject.Templates.SearchTemplate.verifySearchPageIsOpened;

public class SearchTest extends BaseTest {
    public SearchTest() throws IOException {
    }

    @Test
    void verifySearchCanBeUsedFromHPHeader() throws UnsupportedEncodingException {
        useSearchInHeader("test");
        verifySearchPageIsOpened("test");
    }
}