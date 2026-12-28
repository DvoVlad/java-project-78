package hexlet.code.schemas;

public class StringSchema extends BaseSchema<String> {
    @Override
    public boolean isValidValue(Object value) {
        if (value instanceof String s) {
            return isValid(s);
        }
        return false;
    }

    protected boolean isEmptyData(String obj) {
        return obj == null || obj.isEmpty();
    }

    public StringSchema required() {
        conditions.put("required", (obj) -> obj != null && !obj.isEmpty());
        return this;
    }

    public StringSchema minLength(int size) {
        conditions.put(
                "minLength",
                (obj) -> {
                    return obj.length() >= size;
                });
        return this;
    }

    public StringSchema contains(String contain) {
        conditions.put(
                "contains",
                (obj) -> {
                    return obj.contains(contain);
                });
        return this;
    }
}
