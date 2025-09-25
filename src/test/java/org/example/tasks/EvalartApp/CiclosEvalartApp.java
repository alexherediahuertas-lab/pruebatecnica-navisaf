package org.example.tasks.EvalartApp;

import lombok.SneakyThrows;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pe.interbank.ccd.userInterface.EvalartApp.CiclosEvalartAppPage;
import pe.interbank.ccd.userInterface.EvalartApp.LoginPageEvalartApp;
import pe.interbank.ccd.userInterface.consultas.ConsultaOficinasPage;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CiclosEvalartApp implements Task {
    String cantidad;
    String letra;

    public CiclosEvalartApp(String cantidad, String letra) {
        this.cantidad = cantidad;
        this.letra = letra;
    }

    public static CiclosEvalartApp completarCantidadLetras(String cantidad, String letra) {
        return Tasks.instrumented(CiclosEvalartApp.class, cantidad,letra);
    }

    @SneakyThrows
    @Override
    public <T extends Actor> void performAs(T actor) {
        String texto = letra.repeat(Integer.parseInt(cantidad));
        actor.attemptsTo(
                Enter.theValue(texto).into(CiclosEvalartAppPage.TEXT_AREA)
        );
    }
}
