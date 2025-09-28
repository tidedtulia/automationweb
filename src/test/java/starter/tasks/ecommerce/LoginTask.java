package starter.tasks.ecommerce;

import actor.CustomActor;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.ClickOnTarget;
import net.serenitybdd.screenplay.actions.EnterValueIntoTarget;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.openqa.selenium.JavascriptExecutor;
import starter.pages.ecommerce.LoginPage;
import starter.pages.ecommerce.ProductPage;
import starter.tasks.CommonTask;

public class LoginTask {
  public static Map<String, String> sessionStorage = new HashMap<>();

  public static Task loginWithUsernameAndPassword() {
    return Task.called("Login with username and password")
        .whereTheActorAttemptsTo(
            Task.where(
                actor -> {
                  CustomActor customActor = (CustomActor) actor;
                  customActor.attemptsTo(
                      new EnterValueIntoTarget(LoginPage.USERNAME_FIELD, customActor.getUserName()),
                      new EnterValueIntoTarget(
                          LoginPage.PASSWORD_FIELD, customActor.getPassWord()));
                }))
        .withNoReporting();
  }

  public static Task submitForm() {
    return Task.called("Submit form")
        .whereTheActorAttemptsTo(new ClickOnTarget(LoginPage.LOGIN_BUTTON))
        .withNoReporting();
  }

  public static Task showErrorMessage(String errorMessage) {
    return Task.called("Show errormessage '" + errorMessage + "'")
        .whereTheActorAttemptsTo(
            Ensure.that(LoginPage.MESSAGE_ERROR.of(errorMessage)).isDisplayed())
        .withNoReporting();
  }

  private static Task getSessionStorage() {
    return Task.called("Get session storage")
        .whereTheActorAttemptsTo(
            Task.where(
                actor -> {
                  JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
                  String sessionValue =
                      (String)
                          js.executeScript(
                              "return window.sessionStorage.getItem(arguments[0]);",
                              "session-username");
                  sessionStorage.put(actor.getName(), sessionValue);
                }))
        .withNoReporting();
  }

  public static Task loginSuccessfully() {
    return Task.called("Login successfully")
        .whereTheActorAttemptsTo(
            Task.where(
                actor -> {
                  CustomActor customActor = (CustomActor) actor;
                  String sessionValue = sessionStorage.get(customActor.getName());
                  if (sessionValue == null || sessionValue.isEmpty()) {
                    actor.attemptsTo(
                        CommonTask.iAmOnPage("Login"),
                        new EnterValueIntoTarget(
                            LoginPage.USERNAME_FIELD, customActor.getUserName()),
                        new EnterValueIntoTarget(
                            LoginPage.PASSWORD_FIELD, customActor.getPassWord()),
                        submitForm(),
                        Ensure.that(
                                ProductPage.LABEL
                                    .of("Products")
                                    .waitingForNoMoreThan(Duration.ofSeconds(10)))
                            .isDisplayed(),
                        getSessionStorage());
                  } else {
                    actor.attemptsTo(CommonTask.iAmOnPage("Product"));
                  }
                }))
        .withNoReporting();
  }
}
