package org.example.tasks.Navisaf.Parte3;

import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.rest.interactions.Post;
import org.example.endpoint.Endpoint;
import org.example.util.Navisaf.ApiTemplate;


import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ApiCreateUser implements Task {


    private static final String JSON_REQUEST = "/template/users.json";

    private final String name;
    private final String job;


    public ApiCreateUser(String name, String job) {
        this.name = name;
        this.job = job;
    }

    public static ApiCreateUser loadData(String name, String job) {
        return instrumented(ApiCreateUser.class,name,job);
    }

    @Override
    @Step("{0} search all users")
    public <T extends Actor> void performAs(T actor) {
            actor.attemptsTo(
                    Post.to(Endpoint.API_CREATE_USER.getEndpoint())
                            .with(requestSpecification -> requestSpecification
                                    .header("x-api-key", "reqres-free-v1")
                                        .header("Content-Type", "application/json")
                                    .body(ApiTemplate.getTemplate(JSON_REQUEST)
                                            .replace("{name}", name)
                                            .replace("{job}", job)

                                    )
                                    .relaxedHTTPSValidation()
                            )
            );

        Response response = SerenityRest.lastResponse(); // Obtiene la última respuesta
        System.out.println(response.prettyPrint());
        String idValue = response.jsonPath().getString("id");
        OnStage.theActorInTheSpotlight().remember("idValue", idValue);
        System.out.println("El Id creado es: "+idValue);



    }


}
