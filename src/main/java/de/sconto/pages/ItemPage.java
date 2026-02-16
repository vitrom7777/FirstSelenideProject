package de.sconto.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.selector.ByText;
import de.sconto.utils.PropertiesLoader;
import io.cucumber.java.en.And;
import io.cucumber.java.eo.Se;

import static com.codeborne.selenide.Selenide.$;

public class ItemPage {

    private static final String itemNumber = PropertiesLoader.loadProperty("item");

    public ItemPage clickOnItem() {

        $("li:nth-child("+ itemNumber + ")>article>a").shouldBe(Condition.clickable).click();
        return Selenide.page(this);

    }

    public ItemPage clickOnInDenWarencorbButton() {
        $(" button[data-testid=\"addToCartButton\"]");
        return Selenide.page(this);

    }

    public ItemPage enterZip() {
        //$("#zipCode").shouldBe(Condition.visible).scrollTo().setValue("35039");
        $("input[data-testid='zipCodeInput']").shouldBe(Condition.visible).shouldBe(Condition.enabled).scrollTo().setValue("35039");
        return Selenide.page(this);
    }

    public ItemPage clickZumWarenkorbButton() {
       // $(new ByText("In den Warenkorb")).shouldBe(Condition.visible).click();
        $(new ByText("In den Warenkorb")).shouldBe(Condition.visible).click();
        return Selenide.page(ItemPage.class);

    }
}
