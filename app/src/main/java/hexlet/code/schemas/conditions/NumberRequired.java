package hexlet.code.schemas.conditions;

public class NumberRequired implements Condition<Integer> {
    public boolean check(Integer obj) {
        return obj != null;
    }
}
