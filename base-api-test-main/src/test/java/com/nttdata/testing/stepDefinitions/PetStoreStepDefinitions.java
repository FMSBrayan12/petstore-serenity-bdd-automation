package com.nttdata.testing.stepDefinitions;

import com.nttdata.testing.questions.ResponseCode;
import com.nttdata.testing.tasks.GetPetById;
import com.nttdata.testing.tasks.PostPet;
import com.nttdata.testing.tasks.PutPet;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.CoreMatchers.equalTo;

public class PetStoreStepDefinitions {

    public static Logger LOGGER = LoggerFactory.getLogger(PetStoreStepDefinitions.class);

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("el {actor} establece el endpoint de pet store")
    public void elActorEstableceElEndpointDePetStore(Actor actor) {
        actor.whoCan(CallAnApi.at("https://petstore.swagger.io/v2"));
    }

    @When("el {actor} realiza una solicitud GET con un ID válido de mascota")
    public void elActorRealizaUnaSolicitudGETConUnIDValidoDeMascota(Actor actor) {
        // Usar ID fijo que siempre existe en la API de demostración
        actor.attemptsTo(GetPetById.fromEndpoint("1"));
    }

    @When("^el actor crea una mascota con el \"(.*)\" \"(.*)\" \"(.*)\" \"(.*)\" \"(.*)\"$")
    public void elActorCreaUnaMascotaConEl(String id, String name, String status, String category, String photoUrl) {
        theActorInTheSpotlight().attemptsTo(PostPet.fromPage(id, name, status, category, photoUrl));
    }
    @And("^el actor prepara una mascota con el \"(.*)\" \"(.*)\" \"(.*)\" \"(.*)\" \"(.*)\"$")
    public void elActorPreparaUnaMascotaConEl(String id, String name, String status, String category, String photoUrl) {
        theActorInTheSpotlight().attemptsTo(PostPet.fromPage(id, name, status, category, photoUrl));
    }

    @When("^el actor actualiza una mascota con los datos \"(.*)\" \"(.*)\" \"(.*)\"$")
    public void elActorActualizaUnaMascotaConLosDatos(String name, String status, String category) {
        theActorInTheSpotlight().attemptsTo(PutPet.fromPage(name, status, category));
    }

    @Then("el codigo de respuesta debe ser {int}")
    public void elCodigoDeRespuestaDebeSer(int responseCode) {
        theActorInTheSpotlight().should(seeThat("El código de respuesta", ResponseCode.getStatus(), equalTo(responseCode)));
    }

    @Then("el codigo de respuesta para pet store debe ser {int}")
    public void elCodigoDeRespuestaParaPetStoreDebeSer(int responseCode) {
        theActorInTheSpotlight().should(seeThat("El código de respuesta Pet Store", ResponseCode.getStatus(), equalTo(responseCode)));
    }
}
