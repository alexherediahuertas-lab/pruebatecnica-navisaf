package org.example.tasks.Navisaf.Parte3;

import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.rest.interactions.Patch;
import net.serenitybdd.screenplay.rest.interactions.Post;
import org.example.endpoint.Endpoint;
import org.example.util.Navisaf.ApiTemplate;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ApiUpdateUser implements Task {


    private static final String JSON_REQUEST = "/template/users.json";

    private final String nameUpdated;
    private final String jobUpdated;


    public ApiUpdateUser(String nameUpdated, String jobUpdated) {
        this.nameUpdated = nameUpdated;
        this.jobUpdated = jobUpdated;
    }

    public static ApiUpdateUser loadData(String nameUpdated, String jobUpdated) {
        return instrumented(ApiUpdateUser.class,nameUpdated,jobUpdated);
    }

    @Override
    @Step("{0} search all users")
    public <T extends Actor> void performAs(T actor) {
        String idValue = theActorInTheSpotlight().recall("idValue");
        actor.attemptsTo(
                    Patch.to(Endpoint.API_UPDATE_USER.getEndpoint())
                            .with(requestSpecification -> requestSpecification
                                    .header("x-api-key", "reqres-free-v1")
                                        .header("Content-Type", "application/json")
                                    .pathParams("userId", idValue)
                                    .body(ApiTemplate.getTemplate(JSON_REQUEST)
                                            .replace("{name}", nameUpdated)
                                            .replace("{job}", jobUpdated)

                                    )
                                    .relaxedHTTPSValidation()
                            )
            );

        Response response = SerenityRest.lastResponse(); // Obtiene la última respuesta
        System.out.println(response.prettyPrint());
        System.out.println("El Id creado es: "+idValue);



    }


}
