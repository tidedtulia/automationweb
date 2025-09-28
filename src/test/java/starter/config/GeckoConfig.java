package starter.config;

import java.io.File;
import net.thucydides.core.webdriver.WebDriverFacade;
import net.thucydides.core.webdriver.WebDriverFactory;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxDriverLogLevel;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

public class GeckoConfig implements DriverConfig {
  @Override
  public WebDriver createDriver() {
    System.setProperty(
        "webdriver.gecko.driver",
        new File("src/test/resources/webdriver/mac/geckodriver").getAbsolutePath());

    FirefoxOptions options = new FirefoxOptions();
    options.setAcceptInsecureCerts(true);
    options.addArguments("-headless");

    options.setCapability("browserName", "firefox");
    options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
    options.setAcceptInsecureCerts(true);
    options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.DISMISS);
    options.setStrictFileInteractability(true);
    options.setLogLevel(FirefoxDriverLogLevel.INFO);

    FirefoxProfile profile = new FirefoxProfile();
    profile.setPreference("javascript.options.showInConsole", false);
    options.setProfile(profile);

    return new WebDriverFacade(new FirefoxDriver(options), new WebDriverFactory());
  }
}
