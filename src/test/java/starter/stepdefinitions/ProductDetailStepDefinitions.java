package starter.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import starter.tasks.ecommerce.ProductDetailTask;

public class ProductDetailStepDefinitions {
  @Then("I see information of item")
  public void iSeeInformationOfItem(DataTable dataTable) {
    OnStage.theActorInTheSpotlight()
        .attemptsTo(ProductDetailTask.showInformationOfProduct(dataTable));
  }
}
