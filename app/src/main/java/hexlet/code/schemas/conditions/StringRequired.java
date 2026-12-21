package hexlet.code.schemas.conditions;

public class StringRequired implements Condition<String> {
    @Override
    public boolean check(String obj) {
        if (obj == null || obj.isEmpty()) {
            return false;
        }
        return true;
    }
}
