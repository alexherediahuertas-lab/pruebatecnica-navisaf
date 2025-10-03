package org.example.question;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

public class CommonQuestion {

    public static Question<Integer> httpStatusCode() {
        return Question.about("The http status code")
                .answeredBy(
                        actor -> SerenityRest.lastResponse().getStatusCode()
                );
    }
}
