package starter.stepdefinitions.ecommerce;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import starter.tasks.ecommerce.ProductTask;

public class ProductStepDefinitions {
  @Then("I'll see the product page")
  public void iLlSeeTheProductPage() {
    OnStage.theActorInTheSpotlight().attemptsTo(ProductTask.seeProductPage());
  }

  @When("I add an item with name {string}")
  public void iAddAnItemWithNameSauceLabsBackpack(String name) {
    OnStage.theActorInTheSpotlight().attemptsTo(ProductTask.addAnItemWithName(name));
  }

  @Then("the total item is {int}")
  public void theTotalItemIs(int total) {
    OnStage.theActorInTheSpotlight().attemptsTo(ProductTask.totalItemIs(total));
  }

  @When("I remove an item with name {string}")
  public void iRemoveAnItemWithNameSauceLabsBackpack(String name) {
    OnStage.theActorInTheSpotlight().attemptsTo(ProductTask.removeAnItemWithName(name));
  }

  @When("I click on the item has name {string}")
  public void iClickOnTheItemHasNameSauceLabsOnesie(String name) {
    OnStage.theActorInTheSpotlight().attemptsTo(ProductTask.clickOnItemWithName(name));
  }
}
