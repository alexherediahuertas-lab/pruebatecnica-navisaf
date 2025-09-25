package org.example.tasks.EvalartApp;

import lombok.SneakyThrows;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pe.interbank.ccd.userInterface.EvalartApp.CiclosEvalartAppPage;

import java.util.List;
import java.util.stream.Collectors;

import static net.serenitybdd.core.Serenity.getDriver;

public class MultiplosEvalartApp implements Task {
    String número;

    public MultiplosEvalartApp(String número) {
        this.número = número;
    }

    public static MultiplosEvalartApp seleccionarMultiplosDe(String número) {
        return Tasks.instrumented(MultiplosEvalartApp.class, número);
    }

    @SneakyThrows
    @Override
    public <T extends Actor> void performAs(T actor) {
        List<WebElement> checkboxes = getDriver().findElements(By.xpath("//input[@name='checkbox']"));

// Guardar todos los valores en una lista de enteros
        List<Integer> valores = checkboxes.stream()
                .map(e -> Integer.parseInt(e.getAttribute("value")))
                .collect(Collectors.toList());

        System.out.println("Todos los valores: " + valores);

// Convertir número a entero
        int numeroInt = Integer.parseInt(número);

        // Filtrar los múltiplos del número
        List<Integer> multiplos = valores.stream()
                .filter(v -> v % numeroInt == 0)
                .collect(Collectors.toList());

        System.out.println("Múltiplos de " + numeroInt + ": " + multiplos);
        for (WebElement checkbox : checkboxes) {
            int valor = Integer.parseInt(checkbox.getAttribute("value"));
            if (valor % numeroInt == 0) {
                checkbox.click();
            }
        }
    }
}
