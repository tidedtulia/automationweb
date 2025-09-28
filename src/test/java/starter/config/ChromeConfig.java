package starter.config;

import java.io.File;
import net.thucydides.core.webdriver.WebDriverFacade;
import net.thucydides.core.webdriver.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeConfig implements DriverConfig {
  @Override
  public WebDriver createDriver() {
    System.setProperty(
        "webdriver.chrome.driver",
        new File("src/test/resources/webdriver/mac/chromedriver").getAbsolutePath());

    ChromeOptions options = new ChromeOptions();
    options.addArguments(
        "remote-allow-origins=*",
        "test-type",
        "no-sandbox",
        "ignore-certificate-errors",
        "start-maximized",
        "incognito",
        "disable-infobars",
        "disable-gpu",
        "disable-default-apps",
        "disable-popup-blocking",
        "disable-dev-shm-usage",
        "disable-extensions",
        "disable-web-security",
        "disable-translate",
        "disable-logging");
    options.setAcceptInsecureCerts(true);

    return new WebDriverFacade(new ChromeDriver(options), new WebDriverFactory());
  }
}
