package de.sconto.stepDefinitions;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import de.sconto.pages.CartPage;
import de.sconto.pages.HomePage;
import de.sconto.pages.ItemPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;

public class ItemSteps {
    HomePage home;
    ItemPage item;
    CartPage cart;

    @And("User click on first category")
    public void clicks_on_category() {
        home = Selenide.page(HomePage.class);
        home.clickOnCategory();

    }


    @And("User clicks on first item")
    public void clicks_on_item() {
        item = Selenide.page(ItemPage.class);
        item.clickOnItem();
    }

    @And("User adds item to cart")
    public void adds_item_to_cart() {
        item = Selenide.page(ItemPage.class);
        item.clickOnInDenWarencorbButton();
    }

    @And("User clicks on Zum Warenkorb button")
    public void enter_zip_click_button() {
        item = Selenide.page(ItemPage.class);
        item.enterZip();
        item.clickZumWarenkorbButton();


    }
}
