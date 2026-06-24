package com.tradeflow.tests;

import org.testng.annotations.Test;

import com.tradeflow.base.BaseTest;
import com.tradeflow.pages.GooglePage;

public class GoogleTest extends BaseTest {

    @Test
    public void verifyGoogleSearch() {

        GooglePage googlePage =
                new GooglePage(driver);

        googlePage.openGoogle();

        googlePage.search("Selenium WebDriver");

        System.out.println("Google Search Successful");
    }
}