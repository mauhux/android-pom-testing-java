package dev.mauhux.testing.stepDefinitions;

import dev.mauhux.testing.steps.LoginSteps;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class LoginStepDefs {

    @Steps
    LoginSteps loginSteps;

    @Given("que estoy en la aplicacion de Swag Labs")
    public void queEstoyEnLaAplicacionDeSwagLabs() {

    }

    @When("ingreso mis credenciales username {string} y password {string}")
    public void ingresoMisCredencialesUsernameYPassword(String username, String password) {
        loginSteps.login(username, password);
    }

    @Then("el inicio de sesion es exitoso")
    public void elInicioDeSesionEsExitoso() {
        loginSteps.loginSuccess();
    }

    @Then("se muestra el mensaje de error: {string}")
    public void seMuestraElMensajeDeError(String message) {
        loginSteps.validateErrorMessage(message);
    }
}
