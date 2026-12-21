package hexlet.code.schemas.conditions;

public class NumberInRange implements Condition<Integer> {
    private final int start;
    private final int end;

    public NumberInRange(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public boolean check(Integer obj) {
        if (obj == null) {
            return true;
        }
        return obj >= this.start && obj <= this.end;
    }
}
