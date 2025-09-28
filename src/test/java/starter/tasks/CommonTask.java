package starter.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;
import starter.constants.UrlConstants;

public class CommonTask {
  public static Performable threadSleep(int total) {
    return Task.where(
        actor -> {
          try {
            Thread.sleep(total);
          } catch (InterruptedException e) {
            throw new RuntimeException(e);
          }
        });
  }

  public static Task iAmOnPage(String page) {
    String url =
        switch (page) {
          case "Todo" -> UrlConstants.TODOLIST;
          case "Test api" -> UrlConstants.TEST_API;
          case "Login" -> UrlConstants.LOGGIN_PAGE;
          case "Product" -> UrlConstants.PRODUCT_PAGE;
          default -> throw new IllegalArgumentException("Unknown page: " + page);
        };

    return Task.called("I'm on '" + page + "'")
        .whereTheActorAttemptsTo(
            Task.where(
                "{0} opens '" + page + "' page",
                actor -> {
                  WebDriver driver = BrowseTheWeb.as(actor).getDriver();
                  if (driver == null) {
                    throw new IllegalStateException(
                        "No WebDriver found for actor "
                            + actor.getName()
                            + ". Did you forget actor.can(BrowseTheWeb.with(driver))?");
                  }
                  driver.get(url);
                }))
        .withNoReporting();
  }
}
