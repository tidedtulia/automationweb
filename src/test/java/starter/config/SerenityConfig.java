package starter.config;

import org.openqa.selenium.WebDriver;

public class SerenityConfig {
  public static WebDriver getDriver() {
    String driver = System.getProperty("driver", "chrome");
    DriverConfig config = null;

    switch (driver) {
      case "chrome":
        config = new ChromeConfig();
        break;
      default:
        config = new RemoteConfig();
        break;
    }

    return config.createDriver();
  }
}
