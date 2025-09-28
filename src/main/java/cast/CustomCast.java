package cast;

import actor.CustomActor;
import java.lang.reflect.Field;
import java.util.Map;
import net.serenitybdd.screenplay.Ability;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.Cast;

public class CustomCast extends Cast {
  public CustomCast() {
    this(new Ability[0]);
  }

  public CustomCast(Ability[] abilities) {
    super(abilities);
  }

  @Override
  public CustomActor actorNamed(String actorName, Ability... abilities) {
    try {
      System.out.println("--------------------");
      CustomActor actor = null;
      Class<?> cls = Cast.class;
      Field[] fields = cls.getDeclaredFields();
      Cast cast = this;
      for (Field field : fields) {
        field.setAccessible(true);

        if (field.getName().equals("actors")) {
          Map<String, Actor> map = (Map<String, Actor>) field.get(cast);

          if (!map.containsKey(actorName)) {
            CustomActor newActor = new CustomActor(actorName);
            Ability[] var4 = abilities;
            int var5 = abilities.length;

            for (int var6 = 0; var6 < var5; ++var6) {
              Ability doSomething = var4[var6];
              newActor.can(doSomething);
            }

            this.assignGeneralAbilitiesTo(newActor);
            map.put(actorName, newActor);

            field.set(cast, map);
          }

          actor = (CustomActor) map.get(actorName);
        }
      }
      return actor;
    } catch (IllegalAccessException e) {
      throw new RuntimeException(e);
    }
  }
}
