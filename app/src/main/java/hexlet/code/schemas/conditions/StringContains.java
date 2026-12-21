package hexlet.code.schemas.conditions;

public class StringContains implements Condition<String> {
    private final String contain;

    public StringContains(String contain) {
        this.contain = contain;
    }

    @Override
    public boolean check(String obj) {
        if (obj == null || obj.isEmpty()) {
            return true;
        }
        return obj.contains(this.contain);
    }
}
