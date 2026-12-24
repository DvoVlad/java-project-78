package hexlet.code.schemas.conditions;

@FunctionalInterface
public interface Condition<T> {
    boolean check(T obj);
}
