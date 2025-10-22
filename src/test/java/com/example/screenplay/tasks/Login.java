package com.example.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import com.example.screenplay.ui.Targets;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Login implements Task {
    private final String user;
    private final String password;

    public Login(String user, String password) {
        this.user = user;
        this.password = password;
    }

    public static Login withCredentials(String user, String password){
        return new Login(user,password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url("https://www.saucedemo.com/v1/"),
                WaitUntil.the(Targets.USERNAME, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(user).into(Targets.USERNAME),
                Enter.theValue(password).into(Targets.PASSWORD),
                Click.on(Targets.LOGIN_BUTTON)
        );
    }
}
