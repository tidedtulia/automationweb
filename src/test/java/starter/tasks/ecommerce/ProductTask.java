package starter.tasks.ecommerce;

import java.time.Duration;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.ClickOnTarget;
import net.serenitybdd.screenplay.ensure.Ensure;
import starter.pages.ecommerce.ProductPage;

public class ProductTask {
  public static Task seeProductPage() {
    return Task.called("See product page")
        .whereTheActorAttemptsTo(
            Ensure.that(
                    ProductPage.LABEL.of("Products").waitingForNoMoreThan(Duration.ofSeconds(10)))
                .isDisplayed())
        .withNoReporting();
  }

  public static Task addAnItemWithName(String name) {
    return Task.called("Add an item with name '" + name + "'")
        .whereTheActorAttemptsTo(
            Task.where(
                actor -> {
                  String scenarioName = actor.recall("scenario").toString();
                  Double random = (Double) actor.recall("randomNumber");

                  System.out.println(
                      "[addAnItemWithName][scenario: "
                          + scenarioName
                          + "][random: "
                          + random
                          + "]");
                  if (ProductPage.ADD_TO_CART_BUTTON_OF_ITEM
                      .of(name)
                      .waitingForNoMoreThan(Duration.ofSeconds(2))
                      .resolveAllFor(actor)
                      .stream()
                      .findFirst()
                      .isPresent()) {
                    actor.attemptsTo(
                        new ClickOnTarget(ProductPage.ADD_TO_CART_BUTTON_OF_ITEM.of(name)));
                  }
                }))
        .withNoReporting();
  }

  public static Task totalItemIs(int total) {
    return Task.called("Total item is " + total)
        .whereTheActorAttemptsTo(
            Task.where(
                actor -> {
                  if (total != 0) {
                    actor.attemptsTo(
                        Ensure.that(
                                ProductPage.TOTAL_ITEM
                                    .of(String.valueOf(total))
                                    .waitingForNoMoreThan(Duration.ofSeconds(10)))
                            .isDisplayed());
                  } else {
                    actor.attemptsTo(
                        Ensure.that(
                                ProductPage.SHOPPING_CART.waitingForNoMoreThan(
                                    Duration.ofSeconds(10)))
                            .isDisplayed());
                  }
                }))
        .withNoReporting();
  }

  public static Task removeAnItemWithName(String name) {
    return Task.called("Add an item with name '" + name + "'")
        .whereTheActorAttemptsTo(new ClickOnTarget(ProductPage.REMOVE_BUTTON_OF_ITEM.of(name)))
        .withNoReporting();
  }

  public static Task clickOnItemWithName(String name) {
    return Task.called("Click on the item with name '" + name + "'")
        .whereTheActorAttemptsTo(new ClickOnTarget(ProductPage.ITEM_WITH_NAME.of(name)))
        .withNoReporting();
  }
}
