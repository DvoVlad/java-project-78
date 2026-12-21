package hexlet.code.schemas.conditions;

public interface Condition<T> {
    boolean check(T obj);
}
