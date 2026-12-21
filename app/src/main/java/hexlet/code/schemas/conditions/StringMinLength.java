package hexlet.code.schemas.conditions;

public class StringMinLength implements Condition<String> {
    private final int minLength;

    public StringMinLength(int size) {
        this.minLength = size;
    }

    @Override
    public boolean check(String obj) {
        if (obj == null || obj.isEmpty()) {
            return true;
        }
        return obj.length() >= this.minLength;
    }
}
