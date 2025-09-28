package actor;

import net.serenitybdd.screenplay.Actor;

public class CustomActor extends Actor {
  private String role;

  private String userName;

  private String passWord;

  public CustomActor(String name) {
    super(name);
  }

  public String getRole() {
    return role;
  }

  public void setRole(String role) {
    this.role = role;
  }

  public String getPassWord() {
    return passWord;
  }

  public void setPassWord(String passWord) {
    this.passWord = passWord;
  }

  public String getUserName() {
    return userName;
  }

  public void setUserName(String userName) {
    this.userName = userName;
  }

  public static Actor named(String name) {
    return new CustomActor(name);
  }
}
