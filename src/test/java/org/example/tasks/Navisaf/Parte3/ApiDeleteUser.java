package org.example.tasks.Navisaf.Parte3;

import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Delete;
import net.serenitybdd.screenplay.rest.interactions.Get;
import net.serenitybdd.screenplay.rest.interactions.Patch;
import org.example.endpoint.Endpoint;
import org.example.util.Navisaf.ApiTemplate;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ApiDeleteUser implements Task {
    public static ApiDeleteUser delete() {
        return new ApiDeleteUser();
    }

    @Override
    @Step("{0} search all users")
    public <T extends Actor> void performAs(T actor) {
        String idValue = theActorInTheSpotlight().recall("idValue");
        actor.attemptsTo(
                Delete.from(Endpoint.API_DELETE_USER.getEndpoint())
                            .with(requestSpecification -> requestSpecification
                                    .header("x-api-key", "reqres-free-v1")
                                        .header("Content-Type", "application/json")
                                    .pathParams("userId", idValue)
                                    .relaxedHTTPSValidation()
                            )
            );

    }


}
