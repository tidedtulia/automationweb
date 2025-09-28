package starter.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import starter.constants.UrlConstants;

@DefaultUrl(UrlConstants.TODOLIST)
public class TodoListPage extends PageObject {
  public static Target INPUT_FIELD = Target.the("input field").locatedBy("//input[@id='todo']");

  public static Target ADD_BUTTON =
      Target.the("Add button").locatedBy("//button[text()='Add Todo']");

  public static Target MESSAGE =
      Target.the("message '{0}'").locatedBy("//*[contains(text(), '{0}')]");

  // items
  public static Target TITLE_OF_TABLE =
      Target.the("Title of table").locatedBy("//h4[@id='tasks-title']");

  public static Target ITEMS =
      Target.the("Items'").locatedBy("//li[contains(@class, 'list-group-item')]");

  public static Target ITEM_WITH_VALUE =
      Target.the("item with value '{0}'")
          .locatedBy("//li[contains(@class, 'list-group-item')]/p[text()='{0}']");

  public static Target DELETE_OF_ITEM =
      Target.the("Delete button of item has value '{0}'")
          .locatedBy("//li[contains(@class, 'list-group-item') and p[text()='{0}']]/a");

  public static Target CLEAR_ALL_BUTTON =
      Target.the("Clear all items button").locatedBy("//a[@id='clear-todos']");
}
