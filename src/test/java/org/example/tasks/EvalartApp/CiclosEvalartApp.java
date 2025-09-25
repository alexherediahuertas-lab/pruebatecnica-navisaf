package org.example.tasks.EvalartApp;

import lombok.SneakyThrows;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import org.example.userInterface.Navisaf.CiclosEvalartAppPage;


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
