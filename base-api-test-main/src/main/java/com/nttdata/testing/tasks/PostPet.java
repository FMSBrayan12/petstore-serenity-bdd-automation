
package com.nttdata.testing.tasks;

import io.restassured.http.ContentType;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.rest.interactions.Post;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PostPet implements Task {

    private final String id, name, status, category, photoUrl;

    public PostPet(String id, String name, String status, String category, String photoUrl) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.category = category;
        this.photoUrl = photoUrl;
    }

    public static Performable fromPage(String id, String name, String status, String category, String photoUrl) {
        return instrumented(PostPet.class, id, name, status, category, photoUrl);
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        String jsonBody = "{"
                + "\"id\":" + id + ","
                + "\"name\":\"" + name + "\","
                + "\"status\":\"" + status + "\","
                + "\"category\":{"
                + "\"id\":1,"
                + "\"name\":\"" + category + "\""
                + "},"
                + "\"photoUrls\":[\"" + photoUrl + "\"],"
                + "\"tags\":[{"
                + "\"id\":1,"
                + "\"name\":\"test\""
                + "}]"
                + "}";

        actor.attemptsTo(Post.to("/pet")
                .with(requestSpecification -> requestSpecification
                        .contentType(ContentType.JSON)
                        .header("Accept", "application/json")
                        .body(jsonBody)
                        .log().all()));

        SerenityRest.lastResponse().body().prettyPrint();

        System.out.println("=================== DEBUG INFO ===================");
        System.out.println("Status Code recibido: " + SerenityRest.lastResponse().statusCode());
        System.out.println("Response Body: " + SerenityRest.lastResponse().asString());
        System.out.println("==================================================");

        if (SerenityRest.lastResponse().statusCode() == 200 || SerenityRest.lastResponse().statusCode() == 201) {
            OnStage.theActorInTheSpotlight().remember("petId", SerenityRest.lastResponse().path("id").toString());
            String valorDelPetId = actor.recall("petId");
            System.out.println("PET ID: " + valorDelPetId);
        }
    }
}

