package starter.pages.ecommerce;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class ProductDetailPage extends PageObject {
  public static Target PRODUCT_NAME =
      Target.the("Product name '{0}'")
          .locatedBy("//div[@class='inventory_details_name' and text()='{0}']");
  public static Target PRODUCT_DESCRIPTION =
      Target.the("Product description '{0}'")
          .locatedBy("//div[@class='inventory_details_desc' and text()='{0}']");
  public static Target PRICE =
      Target.the("Price").locatedBy("//div[@class='inventory_details_price']");
}
