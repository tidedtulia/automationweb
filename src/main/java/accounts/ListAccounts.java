package accounts;

import java.util.HashMap;
import java.util.Map;

public class ListAccounts {
  private Map<String, Account> mapAccount;
  private static ListAccounts listAccounts;

  private ListAccounts() {}

  private ListAccounts(Map<String, Account> mapAccount) {
    this.mapAccount = mapAccount;
  }

  public static ListAccounts getInstance() {
    if (listAccounts == null) {
      Map<String, Account> map = new HashMap<>();

      map.put("A", new Account("A", "secret_sauce1", "standard_user1"));
      map.put("B", new Account("B", "secret_sauce", "locked_out_user"));
      map.put("C", new Account("C", "secret_sauce", "standard_user"));

      listAccounts = new ListAccounts(map);
    }

    return listAccounts;
  }

  public static Account getByName(String name) {
    return listAccounts.mapAccount.get(name);
  }

  public Map<String, Account> getMapAccount() {
    return mapAccount;
  }
}
