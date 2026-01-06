package com.CoinUpdate.PageObject.Tests;

import com.CoinUpdate.PageObject.Templates.Page404Template;
import framework.test.BaseTest;
import org.testng.annotations.Test;

import java.io.IOException;

public class Page404Test extends BaseTest {

    public Page404Test() throws IOException {
        super();
    }

    @Test(description = "Verify 404 page UI, content, slider and social sections")
    public void verifyThat404PageIsOpenedAndLooksAsExpected() throws InterruptedException {

        logger.info("========== STARTING 404 PAGE TEST ==========");

        Page404Template page404Template = new Page404Template();

        // STEP 1: Open 404 page
        page404Template.open404Page();

        // STEP 2: Verify everything end-to-end
        page404Template.verify404PageCompletely();

        logger.info("========== 404 PAGE TEST COMPLETED ==========");
    }
}