package org.example.tasks.Navisaf.Parte3;

import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;
import net.serenitybdd.screenplay.rest.interactions.Post;
import org.example.endpoint.Endpoint;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ApiReadUser implements Task {


    public static ApiReadUser loadData(String idValue) {
        return instrumented(ApiReadUser.class, idValue);
    }

    @Override
    @Step("{0} search all users")
    public <T extends Actor> void performAs(T actor) {
        String idValue = theActorInTheSpotlight().recall("idValue");
        System.out.println("El idValue es: " + idValue);

        actor.attemptsTo(
                Get.resource(Endpoint.API_GET_USER_BY_ID.getEndpoint())
                        .with(requestSpecification -> requestSpecification
                                .header("x-api-key", "reqres-free-v1")
                                .pathParams("userId", idValue)
                                .relaxedHTTPSValidation()
                        )
        );
        Response response = SerenityRest.lastResponse(); // Obtiene la última respuesta
        System.out.println(response.prettyPrint());


    }


}
