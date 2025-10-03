package org.example.stepdefinition.Navisaf.Parte3;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import org.example.endpoint.BaseUrl;
import org.example.tasks.Navisaf.Parte3.ApiCreateUser;
import org.example.tasks.Navisaf.Parte3.ApiDeleteUser;
import org.example.tasks.Navisaf.Parte3.ApiReadUser;
import org.example.tasks.Navisaf.Parte3.ApiUpdateUser;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.example.question.CommonQuestion.httpStatusCode;
import static org.example.util.Navisaf.ApiStatusCodeCommon.*;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

public class UserStepDefinition {

    @Steps
    BaseUrl base;


    @When("creo un usuario con los datos {string}, {string} al usuario")
    public void creoUnUsuarioConLosDatosAlUsuario(String name, String job) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlApiReqRes()));
        theActorInTheSpotlight().attemptsTo(
                ApiCreateUser.loadData(name, job)
        );
    }

    @Then("la respuesta debe tener el código {int} Created")
    public void laRespuestaDebeTenerElCódigo(int arg0) {
        theActorInTheSpotlight().should(
                seeThat("The http status", httpStatusCode(), equalTo(STATUS_CODE_CREATED))
        );
    }

    @And("la respuesta debe contener el campo {string}, el campo {string}")
    public void laRespuestaDebeContenerElCampoElCampo(String id, String createdAt) {
        Response response = SerenityRest.lastResponse();
        String idValue = response.jsonPath().getString(id);
        String createdAtValue = response.jsonPath().getString(createdAt);

        assertNotNull(idValue, "El campo '" + id + "' no debe ser nulo");
        assertNotNull(createdAtValue, "El campo '" + createdAt + "' no debe ser nulo");
        assertFalse("El campo '" + id + "' no debe estar vacío", idValue.isEmpty());
        assertFalse("El campo '" + createdAt + "' no debe estar vacío", createdAtValue.isEmpty());
    }

    @When("consulto el usuario con {string} recién creado")
    public void consultoElUsuarioConIdReciénCreado(String idValue) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlApiReqRes()));
        theActorInTheSpotlight().attemptsTo(
                ApiReadUser.loadData(idValue)
        );
    }

    @Then("el response debe tener el código no exitoso: {int} Not Found")
    public void elResponseDebeTenerElCódigoExitoso(int arg0) {
        theActorInTheSpotlight().should(
                seeThat("The http status", httpStatusCode(), equalTo(STATUS_CODE_NOT_FOUND))
        );

    }

    @When("actualizo al usuario con los datos {string}, {string}")
    public void actualizoAlUsuarioConLosDatos(String nameUpdated, String jobUpdated) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlApiReqRes()));
        theActorInTheSpotlight().attemptsTo(
                ApiUpdateUser.loadData(nameUpdated, jobUpdated)
        );
    }

    @Then("la respuesta debe tener el código {int} Ok")
    public void laRespuestaDebeTenerElCódigoOk(int arg0) {
        theActorInTheSpotlight().should(
                seeThat("The http status", httpStatusCode(), equalTo(STATUS_CODE_OK))
        );
    }

    @When("elimino el usuario con id recién creado")
    public void eliminoElUsuarioConIdReciénCreado() {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlApiReqRes()));
        theActorInTheSpotlight().attemptsTo(
                ApiDeleteUser.delete()
        );
        // Después de attemptsTo(...)
        Response response = SerenityRest.lastResponse();
        System.out.println("Status code: " + response.getStatusCode());


    }

    @Then("la respuesta debe tener el código {int} No Content")
    public void laRespuestaDebeTenerElCódigoNoContent(int arg0) {
        theActorInTheSpotlight().should(
                seeThat("The http status", httpStatusCode(), equalTo(STATUS_CODE_NO_CONTENT))
        );
    }
}

