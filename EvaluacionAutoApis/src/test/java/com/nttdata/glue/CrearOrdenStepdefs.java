package com.nttdata.glue;

import com.nttdata.steps.CrearOrdenStep;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class CrearOrdenStepdefs {

    @Steps
    CrearOrdenStep crearOrdenStep;

    @When("creo la orden con los datos idOrden {int}, petId {int}, quantity {int}")
    public void creoLaOrdenConLosDatosIdOrdenPetIdQuantity(int idOrden, int petId, int quantity) {

        crearOrdenStep.crearOrden(idOrden, petId, quantity);
    }

    @Then("el código de la respuesta es {int}")
    public void elCódigoDeLaRespuestaEs(int status) {

        crearOrdenStep.validarCodigoRespuesta(status);
    }

}
