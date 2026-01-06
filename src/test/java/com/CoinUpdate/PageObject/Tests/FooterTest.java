package com.CoinUpdate.PageObject.Tests;

import com.CoinUpdate.PageObject.Footer.Footer;
import framework.test.BaseTest;
import org.testng.annotations.Test;

import java.io.IOException;

public class FooterTest extends BaseTest {
    public FooterTest() throws IOException {
    }

    @Test(description = "Print Coin Update footer content")
    public void printFooterDetails() throws InterruptedException {
        logger.info("========== STARTING FOOTER CONTENT TEST ==========");
        Footer footer = new Footer();
        footer.printFooterContent();
        logger.info("========== FOOTER CONTENT TEST COMPLETED ==========");
    }
}