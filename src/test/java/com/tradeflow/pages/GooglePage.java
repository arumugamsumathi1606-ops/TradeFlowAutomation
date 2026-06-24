package com.tradeflow.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class GooglePage {

    WebDriver driver;

    By searchBox = By.name("q");

    public GooglePage(WebDriver driver) {

        this.driver = driver;
    }

    public void openGoogle() {

        driver.get("https://www.google.com");
    }

    public void search(String query) {

        driver.findElement(searchBox)
              .sendKeys(query + Keys.ENTER);
    }
}