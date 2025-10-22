package com.example.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import com.example.screenplay.ui.Targets;

public class Checkout implements Task {
    private final String firstName;
    private final String lastName;
    private final String postalCode;

    public Checkout(String firstName, String lastName, String postalCode){
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

    public static Checkout withDetails(String firstName, String lastName, String postalCode){
        return new Checkout(firstName,lastName,postalCode);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(Targets.CHECKOUT_BUTTON),
                Enter.theValue(firstName).into(Targets.FIRST_NAME),
                Enter.theValue(lastName).into(Targets.LAST_NAME),
                Enter.theValue(postalCode).into(Targets.POSTAL_CODE),
                Click.on(Targets.CONTINUE),
                Click.on(Targets.FINISH)
        );
    }
}
