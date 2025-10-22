package com.example.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import com.example.screenplay.ui.Targets;

public class AddToCart implements Task {
    private final int count;

    public AddToCart(int count){this.count = count;}

    public static AddToCart numberOfItems(int count){return new AddToCart(count);}

    @Override
    public <T extends Actor> void performAs(T actor) {
        for (int i=0;i<count;i++){
            actor.attemptsTo(Click.on(Targets.ITEM_ADD_BUTTON));
        }
        actor.attemptsTo(Click.on(Targets.CART_LINK));
    }
}
