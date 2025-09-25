package org.example.tasks.Navisaf;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.example.userInterface.Navisaf.LoginSauceDemoPage;

public class LoginFormSauceDemo implements Task {

    private String usuario;
    private String password;


    public LoginFormSauceDemo(String usuario, String  password) {
        this.usuario = usuario;
        this.password = password;

    }

    public static LoginFormSauceDemo signIn(String usuario, String  password){
        return Tasks.instrumented(LoginFormSauceDemo.class, usuario,password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(usuario).into(LoginSauceDemoPage.INPUT_USUARIO),
                Enter.theValue(password).into(LoginSauceDemoPage.INPUT_PASSWORD),
                Click.on(LoginSauceDemoPage.BUTTON_LOGIN)

        );
    }
}
