package com.CoinUpdate.PageObject.Tests;

import com.CoinUpdate.PageObject.Header.Header;
import framework.test.BaseTest;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.IOException;

import static framework.browser.Browser.closeUpperWindow;
import static framework.browser.Browser.scrollToTop;

public class HeaderTest extends BaseTest {
    public HeaderTest() throws IOException {
    }

    @Test
    void verifyHeaderExist() {
        Header header =new Header();
        header.verifyHeaderExist();
    }

    @Test
    void verifyHeaderExistAfterScrolling() {
        Header header =new Header();
        header.verifyHeaderExistAfterScrolling();
    }

    @Test()
    void verifyAllFooterHasMandatoryElements() {
        Header header =new Header();
        header.navigateHomeThroughLogo();
    }

    @AfterMethod(alwaysRun = true)
    void navigateBack() {
        closeUpperWindow();
        scrollToTop();
    }
    @Test
    void verifyNavigationMenu(){
        Header header = new Header();
        header.checkMenu();
    }
}