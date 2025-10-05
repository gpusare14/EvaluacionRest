package com.nttdata.glue;

import com.nttdata.steps.ConsultaOrdenSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class ConsultaOrdenStepdefs {

    @Steps
    ConsultaOrdenSteps consultaOrdenSteps;

    @Given("estoy en la pagina de la Store")
    public void estoyEnLaPaginaDeLaStore() {

    }


    @When("hago la consulta de la orden con el id {int}")
    public void hagoLaConsultaDeLaOrdenConElId(int idOrden) {
        consultaOrdenSteps.consultarOrden(idOrden);
    }


    @Then("el código de la respuesta de la orden es {int}")
    public void elCódigoDeLaRespuestaDeLaOrdenEs(int status) {
        consultaOrdenSteps.validarCodigoRespuesta(status);
    }
}
