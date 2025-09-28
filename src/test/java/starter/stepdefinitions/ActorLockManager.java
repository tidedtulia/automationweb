package starter.stepdefinitions;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class ActorLockManager {
  private static final Map<String, ReentrantLock> locks = new ConcurrentHashMap<>();

  public static void lock(String name) {
    locks.computeIfAbsent(name, n -> new ReentrantLock()).lock();
  }

  public static void unlock(String name) {
    ReentrantLock lock = locks.get(name);

    if (lock != null) {
      lock.unlock();
    }
  }
}
