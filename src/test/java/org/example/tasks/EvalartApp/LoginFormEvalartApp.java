package org.example.tasks.EvalartApp;

import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Hit;
import org.openqa.selenium.Keys;
import pe.interbank.ccd.userInterface.EvalartApp.LoginPageEvalartApp;
import pe.interbank.ccd.userInterface.LoginPage;

public class LoginFormEvalartApp implements Task {

    private String user;
    private String pass;


    public LoginFormEvalartApp(DataTable data) {
        this.user = data.row(1).get(0);
        this.pass = data.row(1).get(1);

    }

    public static LoginFormEvalartApp signIn(DataTable data){
        return Tasks.instrumented(LoginFormEvalartApp.class, data);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(user).into(LoginPageEvalartApp.INPUT_USUARIO),
                Enter.theValue(pass).into(LoginPageEvalartApp.INPUT_PASSWORD),
                Click.on(LoginPageEvalartApp.BUTTON_LOGIN)

        );
    }
}
