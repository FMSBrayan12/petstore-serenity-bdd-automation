
package com.nttdata.testing.tasks;

import io.restassured.http.ContentType;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PutPet implements Task {

    private final String name, status, category;

    public PutPet(String name, String status, String category) {
        this.name = name;
        this.status = status;
        this.category = category;
    }

    public static Performable fromPage(String name, String status, String category) {
        return instrumented(PutPet.class, name, status, category);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String petId = actor.recall("petId");

        String jsonBody = "{"
                + "\"id\":" + petId + ","
                + "\"name\":\"" + name + "\","
                + "\"status\":\"" + status + "\","
                + "\"category\":{"
                + "\"id\":1,"
                + "\"name\":\"" + category + "\""
                + "},"
                + "\"photoUrls\":[\"https://example.com/updated.jpg\"],"
                + "\"tags\":[{"
                + "\"id\":1,"
                + "\"name\":\"updated\""
                + "}]"
                + "}";

        actor.attemptsTo(Put.to("/pet")
                .with(requestSpecification -> requestSpecification
                        .contentType(ContentType.JSON)
                        .header("Accept", "application/json")
                        .body(jsonBody)
                        .log().all()));

        SerenityRest.lastResponse().body().prettyPrint();
        System.out.println("PUT PET ID: " + petId + " - Status Code: " + SerenityRest.lastResponse().statusCode());
    }
}
