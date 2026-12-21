package hexlet.code.schemas.conditions;

public class NumberIsPositive implements Condition<Integer> {
    public boolean check(Integer obj) {
        if (obj == null) {
            return true;
        }
        return obj > 0;
    }
}
