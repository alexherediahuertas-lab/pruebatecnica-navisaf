package pe.interbank.ccd.stepdefinition.autenticacion;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import pe.interbank.ccd.endpoint.BaseUrl;
import pe.interbank.ccd.endpoint.Users;
import pe.interbank.ccd.task.autenticacion.AuthenticationRole;
import pe.interbank.ccd.task.autenticacion.AuthenticationRoleToken;
import pe.interbank.ccd.task.autenticacion.AuthenticationRoleTokenV2;
import pe.interbank.ccd.task.status.ValidacionStatusServicio;
import pe.interbank.ccd.util.ConfigurationApis;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static pe.interbank.ccd.question.generic.CommonQuestion.httpStatusCode;
import static pe.interbank.ccd.util.ApiCommon.*;

public class AuthenticationRoleStepDefinition {

    @Steps
    BaseUrl base;
    @Given("Administrador tiene los permisos para generar un token")
    public void administradorTieneLosPermisosParaGenerarUnToken() {
        theActorCalled("Administrador").whoCan(CallAnApi.at(base.getUrlCobisIn()));
    }
    @When("se crea el token con las credenciales")
    public void seCreaElTokenConLasCredenciales(DataTable datos) {
        theActorInTheSpotlight().attemptsTo(
                AuthenticationRole.loadData(datos)
        );
    }

    @When("se crea el token con las credenciales respectivas")
    public void seCreaElTokenConLasCredencialesrespectivas() {
        theActorInTheSpotlight().attemptsTo(
                AuthenticationRoleToken.loadData(Users.API_USER_TOKEN.getEndpoint(),Users.API_PASS_TOKEN.getEndpoint())
                //AuthenticationRoleToken.loadData(Users.API_USER_TOKEN_PIP.getEndpoint(),Users.API_PASS_TOKEN_PIP.getEndpoint())
        );
    }
    @When("^se crea el token con las siguientes credenciales (.*), (.*)")
    public void seCreaElTokenConLasSiguientesCredenciales(String usuario, String password) {
        theActorInTheSpotlight().attemptsTo(
                AuthenticationRoleToken.loadData(usuario,password)
        );
    }

    @When("^se crea el token con las siguientes informacion (.*), (.*), (.*), (.*), (.*)")
    public void seCreaElTokenConLasSiguientesInformacionUserLoginPassword(String usuario, String pass, String subsidiary, String branch, String role) {
        theActorInTheSpotlight().attemptsTo(
                AuthenticationRoleTokenV2.loadData(usuario,pass,subsidiary,branch,role)
        );
    }

    @Then("se crea el token de forma exitosa")
    public void seCreaElTokenDeFormaExitosa() {
        String PATH_SCHEMA = "schema/user/createUser.json";
        theActorInTheSpotlight().should(
                seeThat(httpStatusCode(), equalTo(STATUS_CODE_CREATED))
        );
    }

    @Then("validamos que el token se creo exitosamente")
    public void validamosQueElTokenCreoExito() {
        String PATH_SCHEMA = "schema/user/createUser.json";
        theActorInTheSpotlight().should(
                seeThat(httpStatusCode(), equalTo(STATUS_CODE_CREATED))
        );
    }

    @Then("validamos que el token fue creado exitosamente")
    public void validamosQueElTokenCreoExitosamente() {
        theActorInTheSpotlight().should(
                seeThat(httpStatusCode(), equalTo(STATUS_CODE_OK))
        );
    }


    @Then("^se valida que el servicio de token responda con status (.*)")
    public void seValidaQueElTokenRespondaConStatus(String status ) {
        theActorInTheSpotlight().attemptsTo(
                ValidacionStatusServicio.loadData(status)
        );
    }
}
