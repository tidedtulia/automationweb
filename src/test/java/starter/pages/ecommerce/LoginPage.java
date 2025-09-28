package starter.pages.ecommerce;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import starter.constants.UrlConstants;

@DefaultUrl(UrlConstants.LOGGIN_PAGE)
public class LoginPage extends PageObject {
  public static final Target USERNAME_FIELD =
      Target.the("Username field").locatedBy("//input[@data-test='username']");
  public static final Target PASSWORD_FIELD =
      Target.the("Password field").locatedBy("//input[@data-test='password']");
  public static final Target LOGIN_BUTTON =
      Target.the("Login button").locatedBy("//input[@id='login-button']");
  public static final Target MESSAGE_ERROR =
      Target.the("Message error '{0}'").locatedBy("//h3[normalize-space()='{0}']");
}
