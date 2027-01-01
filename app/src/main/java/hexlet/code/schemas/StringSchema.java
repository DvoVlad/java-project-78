package hexlet.code.schemas;

public class StringSchema extends BaseSchema<String> {
    public StringSchema() {
        conditions.put("required", (obj) -> obj != null && !obj.isEmpty());
    }

    @Override
    public boolean isValidValue(Object value) {
        if (value instanceof String s) {
            return isValid(s);
        }
        return false;
    }

    public StringSchema required() {
        this.required = true;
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
