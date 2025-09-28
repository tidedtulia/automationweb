package starter.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.screenplay.targets.Target;
import starter.constants.UrlConstants;

@DefaultUrl(UrlConstants.TEST_API)
public class TestApiPage {
  public static Target INPUT = Target.the("Input").locatedBy("//input[@type='url']");
  public static Target BUTTON = Target.the("button").locatedBy("//button[@id='submit']");
}
