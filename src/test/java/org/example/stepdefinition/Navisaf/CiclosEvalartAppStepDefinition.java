package org.example.stepdefinition.EvalartApp;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.example.tasks.EvalartApp.CiclosEvalartApp;
import org.example.tasks.EvalartApp.MultiplosEvalartApp;
import org.example.userInterface.EvalartApp.CiclosEvalartAppPage;
import org.example.util.EvalartApp.UtilsEvalartApp;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.core.Serenity.getDriver;
import static net.serenitybdd.screenplay.actors.OnStage.setTheStage;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CiclosEvalartAppStepDefinition {

    @Managed
    WebDriver browser;

    @Steps(shared = true)
    Actor actor = Actor.named("Usuario");

    @Before
    public void config() {
        setTheStage(new OnlineCast());
        actor.can(BrowseTheWeb.with(browser));
    }

    @Given("Dado que te encuentras en el Ciclo {string}")
    public void dadoQueTeEncuentrasEnElCiclo(String arg0) {

    }

//    @When("completas el Text Area con la {string} de {string}")
//    public void completasElTextAreaConLaDe(String cantidad, String letras) {
//        String textCantidadLetra = CiclosEvalartAppPage.TEXT_CANTIDAD_LETRA.resolveFor(theActorInTheSpotlight()).getText();
//        // Usamos regex para extraer el número
//        Pattern pattern1 = Pattern.compile("\\d+");
//        Matcher matcher1 = pattern1.matcher(textCantidadLetra);
//
//        int numero = 0;
//        if (matcher1.find()) {
//            numero = Integer.parseInt(matcher1.group());
//            System.out.println("Número capturado: " + numero);
//        }

    /// / Regex para lo que esté entre comillas
//        Pattern pattern2 = Pattern.compile("\"([A-Za-z])\"");
//        Matcher matcher2 = pattern2.matcher(textCantidadLetra);
//        String letra = "";
//        if (matcher2.find()) {
//            letra = matcher2.group(1); // Captura solo el contenido entre comillas
//            System.out.println("Letra capturada: " + letra);
//        }
//
//        String texto = letra.repeat(numero);
//        actor.attemptsTo(
//                Enter.theValue(texto).into(CiclosEvalartAppPage.TEXT_AREA)
//        );
//    }

//    @Then("se resuelve la primera operación matemática")
//    public void seCompletaElFormularioConLosDatosSolicitados() {
//        String textOperacion1 = CiclosEvalartAppPage.TEXT_OPERACION.resolveFor(theActorInTheSpotlight()).getText();
//        String texto = textOperacion1.substring(0, textOperacion1.length() - 2);
//        System.out.println("Valor de la web: " + textOperacion1);
//        System.out.println("Texto para operar: " + texto);
//
//        Expression expression = new ExpressionBuilder(texto).build();
//
//        double resultado = expression.evaluate();
//        String resultadoComoString = String.valueOf((int) resultado);
//
//        System.out.println("Resultado: " + resultadoComoString);
//
//        JavascriptExecutor js = (JavascriptExecutor) getDriver();
//        WebElement radio = getDriver().findElement(By.xpath("//input[@value='" + resultadoComoString + "']"));
//        js.executeScript("arguments[0].click();", radio);
//    }
//    @And("Selecciona todos los multiplos del {string}")
//    public void seleccionaTodosLosMultiplosDel(String número) {
//        theActorInTheSpotlight().attemptsTo(
//                MultiplosEvalartApp.seleccionarMultiplosDe(número)
//        );
//    }
//    @And("se resuelve la segunda operación matemática")
//    public void seResuelveLaSegundaOperaciónMatemática() {
//        String textOperacion2 = CiclosEvalartAppPage.TEXT_OPERACION2.resolveFor(theActorInTheSpotlight()).getText();
//        System.out.println("Valor de la web: " + textOperacion2);
//
//        Expression expression = new ExpressionBuilder(textOperacion2).build();
//
//        double resultado2 = expression.evaluate();
//        String resultado2ComoString = String.valueOf((int) resultado2);
//
//        System.out.println("Resultado 2: " + resultado2ComoString);
//
//        JavascriptExecutor js = (JavascriptExecutor) getDriver();
//        WebElement select = getDriver().findElement(By.xpath("//select[@name='select']"));
//
//        // Cambiar el valor del select
//        js.executeScript("arguments[0].value='" + resultado2ComoString + "';", select);
//
//        // Disparar evento change para que el frontend lo detecte
//        js.executeScript("arguments[0].dispatchEvent(new Event('change'));", select);
//
//        WebElement buttonEnviar = getDriver().findElement(By.xpath("//button[normalize-space()='Enviar']"));
//        js.executeScript("arguments[0].click();", buttonEnviar);
//        theActorInTheSpotlight().attemptsTo(UtilsEvalartApp.Esperar.por(10000));
//    }

    @When("completas el Text Area con la Cantidad de Letra, se resuelven las operaciones matemáticas seleccionando todos los multiplos del Número")
    public void completasElTextAreaConLaDeYOperaciones(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String ciclo = row.get("Ciclo");
            String cantidad = row.get("Cantidad");
            String letra = row.get("Letra");
            String número = row.get("Número");
            // Aquí llamas a tus métodos de automatización usando los valores de cada fila
            //PRIMERA PARTE - COMPLETAR TEXT AREA
            theActorInTheSpotlight().attemptsTo(
                    CiclosEvalartApp.completarCantidadLetras(cantidad, letra)
            );
            //SEGUNDA PARTE - RADIO BUTTONS
            String textOperacion1 = CiclosEvalartAppPage.TEXT_OPERACION.resolveFor(theActorInTheSpotlight()).getText();
            String texto = textOperacion1.substring(0, textOperacion1.length() - 2);
            System.out.println("Valor de la web: " + textOperacion1);
            System.out.println("Texto para operar: " + texto);

            Expression expression = new ExpressionBuilder(texto).build();

            double resultado = expression.evaluate();
            String resultadoComoString = String.valueOf((int) resultado);

            System.out.println("Resultado: " + resultadoComoString);

            JavascriptExecutor js = (JavascriptExecutor) getDriver();
            WebElement radio = getDriver().findElement(By.xpath("//input[@value='" + resultadoComoString + "']"));
            js.executeScript("arguments[0].click();", radio);

            //TERCERA PARTE - MULTIPLOS
            theActorInTheSpotlight().attemptsTo(
                    MultiplosEvalartApp.seleccionarMultiplosDe(número)
            );
            //CUARTA PARTE - SELECT
            String textOperacion2 = CiclosEvalartAppPage.TEXT_OPERACION2.resolveFor(theActorInTheSpotlight()).getText();
            System.out.println("Valor de la web: " + textOperacion2);

            Expression expression2 = new ExpressionBuilder(textOperacion2).build();

            double resultado2 = expression2.evaluate();
            String resultado2ComoString = String.valueOf((long) resultado2);

            System.out.println("Resultado 2: " + resultado2ComoString);

            JavascriptExecutor js2 = (JavascriptExecutor) getDriver();
            WebElement select = getDriver().findElement(By.xpath("//select[@name='select']"));

            // Cambiar el valor del select
            js2.executeScript("arguments[0].value='" + resultado2ComoString + "';", select);

            // Disparar evento change para que el frontend lo detecte
            js2.executeScript("arguments[0].dispatchEvent(new Event('change'));", select);

            WebElement buttonEnviar = getDriver().findElement(By.xpath("//button[normalize-space()='Enviar']"));
            js.executeScript("arguments[0].click();", buttonEnviar);
            theActorInTheSpotlight().attemptsTo(UtilsEvalartApp.Esperar.por(3000));

        }
    }
    @When("Presionas el botón correcto")
    public void presionasElBotónCorrecto() {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();

        // Obtenemos la cantidad de botones al inicio
        int totalBotones = getDriver().findElements(By.xpath("//button[@name='button_option']")).size();

        for (int i = 0; i < totalBotones; i++) {
            // Volvemos a buscar el botón en cada iteración para evitar StaleElementReferenceException
            List<WebElement> botones = getDriver().findElements(By.xpath("//button[@name='button_option']"));
            WebElement boton = botones.get(i);
            js.executeScript("arguments[0].click();", boton);
        }
    }
}

