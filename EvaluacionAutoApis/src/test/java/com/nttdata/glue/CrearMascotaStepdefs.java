package com.nttdata.glue;

import com.nttdata.steps.CrearMascotaStep;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class CrearMascotaStepdefs {

    @Steps
    CrearMascotaStep crearMascotaStep;

    @When("creo la mascota con los datos id {int}, category {string}, name {string}")
    public void creoLaMascotaConLosDatosIdCategoryName(int id, String category, String name) {
        crearMascotaStep.crearMascota(id, category, name);
    }

    @Then("el código de respuesta es {int}")
    public void elCódigoDeRespuestaEs(int statusCode) {
        crearMascotaStep.validarCodigoRespuesta(statusCode);
    }


}
