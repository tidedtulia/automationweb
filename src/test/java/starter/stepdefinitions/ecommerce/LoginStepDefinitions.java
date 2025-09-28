package starter.stepdefinitions.ecommerce;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import starter.tasks.ecommerce.LoginTask;

public class LoginStepDefinitions {
  @Given("I logging with username and password")
  public void iLoggingWithUsernameAndPassword() {
    OnStage.theActorInTheSpotlight().attemptsTo(LoginTask.loginWithUsernameAndPassword());
  }

  @When("I submit form")
  public void iSubmitForm() {
    OnStage.theActorInTheSpotlight().attemptsTo(LoginTask.submitForm());
  }

  @Then("I'll see the error {string}")
  public void iLlSeeTheError(String errorMessage) {
    OnStage.theActorInTheSpotlight().attemptsTo(LoginTask.showErrorMessage(errorMessage));
  }

  @And("I've logged successfully")
  public void iVeLoggedSuccessfully() {
    OnStage.theActorInTheSpotlight().attemptsTo(LoginTask.loginSuccessfully());
  }
}
