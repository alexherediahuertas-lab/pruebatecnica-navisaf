package org.example.stepdefinition.EvalartApp;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;
import org.example.question.ElementIsVisible;
import org.example.tasks.AbrirPaginaPrincipal;
import org.example.tasks.EvalartApp.LoginFormEvalartApp;
import org.example.userInterface.EvalartApp.LoginPageEvalartApp;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;

public class LoginEvalartAppStepDefinition {

    @Managed
    WebDriver browser;
    @Steps(shared = true)

    Actor actor = Actor.named("Usuario");

    @Before
    public void config() {
        setTheStage(new OnlineCast());
    }

    private static EnvironmentVariables environmentVariables;

//    @Given("el postulante ingreso al login de Evarlart App")
//    public void userGoTo() {
//        actor.can(BrowseTheWeb.with(browser));
//        theActorCalled(actor.getName()).wasAbleTo(AbrirPaginaPrincipal.open(EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("baseurl")));
//    }
    @Given("el postulante ingreso al login de Evarlart App")
    public void elPostulanteIngresoAlLoginDeEvarlartApp() {
        actor.can(BrowseTheWeb.with(browser));
        theActorCalled(actor.getName()).wasAbleTo(AbrirPaginaPrincipal.open(EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("baseurl")));
    }


    @When("inicie sesion con credenciales validas en Evarlart App")
    public void loginEvarlarApp(DataTable data) {
        theActorInTheSpotlight().attemptsTo(
                LoginFormEvalartApp.signIn(data)
        );
    }

    @Then("se loguea ubicándose en el apartado de la Prueba de Automatización")
    public void assertLoginEvarlartApp() {
        theActorInTheSpotlight().should(
                seeThat(ElementIsVisible.onThePage(LoginPageEvalartApp.H1_PRUEBA_DE_AUTOMATIZACION))
        );
    }

}
