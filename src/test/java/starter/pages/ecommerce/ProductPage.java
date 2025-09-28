package starter.pages.ecommerce;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import starter.constants.UrlConstants;

@DefaultUrl(UrlConstants.PRODUCT_PAGE)
public class ProductPage extends PageObject {
  public static final Target LABEL =
      Target.the("Label {0}").locatedBy("//div[@class='product_label']");

  public static final Target ADD_TO_CART_BUTTON_OF_ITEM =
      Target.the("'Add to cart' button of product with name '{0}'")
          .locatedBy(
              "//div[@class='inventory_item' and *//div[contains(text(), '{0}')]]//button[contains(text(), 'ADD TO CART')]");

  public static final Target SHOPPING_CART =
      Target.the("Shopping cart").locatedBy("//div[@id='shopping_cart_container']");

  public static final Target TOTAL_ITEM =
      Target.the("total item is {0}")
          .locatedBy("//div[@id='shopping_cart_container']//span[text()='{0}']");

  public static final Target REMOVE_BUTTON_OF_ITEM =
      Target.the("'Add to cart' button of product with name '{0}'")
          .locatedBy(
              "//div[@class='inventory_item' and *//div[contains(text(), '{0}')]]//button[contains(text(), 'REMOVE')]");

  public static final Target ITEM_WITH_NAME =
      Target.the("Product with name '{0}'")
          .locatedBy(
              "//div[@class='inventory_item' and *//div[contains(text(), '{0}')]]//div[@class='inventory_item_name']");
}
