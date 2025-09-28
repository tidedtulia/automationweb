package starter.stepdefinitions;

import accounts.Account;
import accounts.ListAccounts;
import actor.CustomActor;
import cast.CustomCast;
import com.google.gson.Gson;
import io.cucumber.java.*;
import io.cucumber.java.en.Given;
import java.net.MalformedURLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import org.openqa.selenium.WebDriver;
import starter.config.SerenityConfig;
import starter.excel.ExcelReader;
import starter.tasks.CommonTask;

public class CommonStepDefinitions {
  public static Map<String, WebDriver> webDriverMap = new HashMap<>();

  public static Map<String, Account> accountMap = ListAccounts.getInstance().getMapAccount();

  public static final ThreadLocal<String> currentActorName = new ThreadLocal<>();

  public Scenario scenario;

  @BeforeAll
  public static void beforeAll() {
    //    accountMap.forEach(
    //        (name, account) -> {
    //          WebDriver driver = webDriverMap.get(name);
    //
    //          if (driver == null) {
    //            driver = SerenityConfig.getDriver();
    //            webDriverMap.put(name, driver);
    //          }
    //        });
  }

  @Before
  public void beforeTest(Scenario scenario) {
    this.scenario = scenario;
    OnStage.setTheStage(new CustomCast());
    ExcelReader.getInstance();
  }

  @After
  public void afterTest() {
    List<Map<String, String>> data = ExcelReader.getInstance().getData();

    System.out.println(new Gson().toJson(data));
    CustomActor customActor = (CustomActor) OnStage.theActorInTheSpotlight();
    String scenarioName = customActor.recall("scenario").toString();
    Double random = (Double) customActor.recall("randomNumber");
    System.out.println("[after][scenario: " + scenarioName + "][random: " + random + "]");

    customActor.attemptsTo(CommonTask.threadSleep(1000));
    String actorName = currentActorName.get();
    if (actorName != null) {
      ActorLockManager.unlock(actorName);
      currentActorName.remove();
    }
  }

  @AfterAll
  public static void afterAll() {
    System.out.println("--------After all----------");
    webDriverMap.forEach(
        (name, webDriver) -> {
          if (webDriver != null) {
            System.out.println("name: " + name);
            webDriver.quit();
          }
        });
  }

  @Given("I'm {string}")
  public void iM(String name) throws MalformedURLException {
    ActorLockManager.lock(name);
    currentActorName.set(name);

    Account account = accountMap.get(name);

    CustomActor actor = (CustomActor) OnStage.theActorCalled(name);
    actor.setRole("role");
    actor.setUserName(account.getUserName());
    actor.setPassWord(account.getPassWord());

    WebDriver webDriver = webDriverMap.get(name);

    if (webDriver == null) {
      webDriver = SerenityConfig.getDriver();
      webDriverMap.put(name, webDriver);
    }

    String scenarioName = scenario.getName();
    Double randomNumber = Math.random();

    System.out.println("[before][scenario: " + scenarioName + "][random: " + randomNumber + "]");
    actor.remember("scenario", scenarioName);
    actor.remember("randomNumber", randomNumber);
    actor.can(BrowseTheWeb.with(webDriverMap.get(name)));
  }

  @Given("I'm on {string} page")
  public void iAmOnPage(String page) {
    OnStage.theActorInTheSpotlight().attemptsTo(CommonTask.iAmOnPage(page));
  }
}
