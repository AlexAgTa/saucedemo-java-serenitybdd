package com.example.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class Targets {
    public static final Target USERNAME = Target.the("username field").located(By.id("user-name"));
    public static final Target PASSWORD = Target.the("password field").located(By.id("password"));
    public static final Target LOGIN_BUTTON = Target.the("login button").located(By.id("login-button"));

    public static final Target ITEM_ADD_BUTTON = Target.the("add button by id").located(By.cssSelector("button.btn_inventory"));
    public static final Target CART_LINK = Target.the("cart link").located(By.cssSelector("a.shopping_cart_link"));

    public static final Target CHECKOUT_BUTTON = Target.the("checkout button").located(By.id("checkout"));
    public static final Target FIRST_NAME = Target.the("first name").located(By.id("first-name"));
    public static final Target LAST_NAME = Target.the("last name").located(By.id("last-name"));
    public static final Target POSTAL_CODE = Target.the("postal code").located(By.id("postal-code"));
    public static final Target CONTINUE = Target.the("continue").located(By.id("continue"));
    public static final Target FINISH = Target.the("finish").located(By.id("finish"));
    public static final Target COMPLETE_HEADER = Target.the("complete header").located(By.cssSelector("h2.complete-header"));
}
