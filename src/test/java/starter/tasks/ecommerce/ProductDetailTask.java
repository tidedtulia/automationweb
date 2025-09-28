package starter.tasks.ecommerce;

import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;
import starter.pages.ecommerce.ProductDetailPage;

public class ProductDetailTask {
  public static Task showInformationOfProduct(DataTable dataTable) {
    return Task.called("Show information")
        .whereTheActorAttemptsTo(
            Ensure.that(ProductDetailPage.PRODUCT_NAME.of(dataTable.cell(1, 0))).isDisplayed())
        .withNoReporting();
  }
}
