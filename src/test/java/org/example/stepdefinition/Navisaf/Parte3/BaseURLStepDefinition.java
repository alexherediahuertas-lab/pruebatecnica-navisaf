package org.example.stepdefinition.Navisaf.Parte3;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import org.example.endpoint.BaseUrl;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
public class BaseURLStepDefinition {

    @Steps
    BaseUrl base;
    @Given("Postulante generará peticiones en la API de Reqres")
    public void postulanteGeneraráPeticionesEnLaAPIDeReqres() {
        theActorCalled("Postulante").whoCan(CallAnApi.at(base.getUrlApiReqRes()));
    }

}
