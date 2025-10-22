package com.example.screenplay.tests;

import net.serenitybdd.junit.runners.SerenityRunner;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.annotations.Managed;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

import com.example.screenplay.tasks.Login;
import com.example.screenplay.tasks.AddToCart;
import com.example.screenplay.tasks.Checkout;
import com.example.screenplay.models.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.questions.Resolution;
import net.serenitybdd.screenplay.ui.PageElement;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

import static org.junit.Assert.assertTrue;
import com.example.screenplay.ui.Targets;

@RunWith(SerenityRunner.class)
public class E2EFlowTest {

    @Managed
    WebDriver hisBrowser;

    private Actor juan = Actor.named("Juan");

    @Before
    public void setUp(){
        juan.can(BrowseTheWeb.with(hisBrowser));
    }

    @Test
    public void complete_purchase_flow(){
        // load fixtures from src/test/resources/fixtures/user.json
        ObjectMapper mapper = new ObjectMapper();
        User user = null;
        try (InputStream is = getClass().getResourceAsStream("/fixtures/user.json")){
            user = mapper.readValue(is, User.class);
        } catch (Exception e){
            throw new RuntimeException("Could not load fixture user.json", e);
        }

    juan.attemptsTo(Login.withCredentials(user.username,user.password));

    // verify login successful: products page visible
    Target inventoryContainer = Target.the("inventory container").located(By.id("inventory_container"));
    assertTrue(inventoryContainer.resolveFor(juan).isVisible());
    // add two items
    juan.attemptsTo(AddToCart.numberOfItems(2));

    // verify cart count shows 2 items (badge)
    Target cartBadge = Target.the("cart badge").located(By.cssSelector("span.shopping_cart_badge"));
    assertTrue(cartBadge.resolveFor(juan).isVisible());
    String badgeText = cartBadge.resolveFor(juan).getText();
    assertTrue("Cart badge should show 2", badgeText.equals("2"));
        // checkout
    juan.attemptsTo(Checkout.withDetails(user.firstName,user.lastName,user.postalCode));

    // assert finish message visible
    assertTrue(Targets.COMPLETE_HEADER.resolveFor(juan).isVisible());
    }
}
