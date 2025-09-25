package org.example.stepdefinition.Navisaf;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.model.util.EnvironmentVariables;
import org.example.question.ElementIsVisible;
import org.example.tasks.AbrirPaginaPrincipal;
import org.example.tasks.Navisaf.LoginFormSauceDemo;
import org.example.userInterface.Navisaf.LoginSauceDemoPage;
import org.example.userInterface.Navisaf.ProductsSauceDemoPage;
import org.json.JSONObject;
import org.openqa.selenium.WebDriver;

import java.nio.file.Files;
import java.nio.file.Paths;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginNavisafStepDefinition {

    @Managed
    WebDriver browser;
    @Steps(shared = true)

    Actor actor = Actor.named("Usuario");

    @Before
    public void config() {
        setTheStage(new OnlineCast());
    }

    private static EnvironmentVariables environmentVariables;

    @Given("que el usuario accede a la página SauceDemo")
    public void queElUsuarioAccedeALaPáginaSauceDemo() {
        actor.can(BrowseTheWeb.with(browser));
        theActorCalled(actor.getName()).wasAbleTo(AbrirPaginaPrincipal.open(EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("baseurl")));
    }

    @When("inicia sesión con credenciales válidas")
    public void iniciaSesionConCredencialesValidas() throws Exception {
        String content = new String(Files.readAllBytes(Paths.get("src/test/resources/data/credenciales.json")));
        JSONObject json = new JSONObject(content);
        String usuario = json.getString("usuario");
        String password = json.getString("password");

        // Aquí tu lógica para iniciar sesión con usuario y password
        theActorInTheSpotlight().attemptsTo(
                LoginFormSauceDemo.signIn(usuario, password)
        );
    }

    @Then("se loguea ubicándose en el apartado de Swag Labs - Products")
        public void assertLoginSauceDemo() {
            theActorInTheSpotlight().should(
                    seeThat(ElementIsVisible.onThePage(LoginSauceDemoPage.TITLE_PRODUCTS))
            );
        }

}


