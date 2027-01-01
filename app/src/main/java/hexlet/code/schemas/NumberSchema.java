package hexlet.code.schemas;

public class NumberSchema extends BaseSchema<Integer> {
    public NumberSchema() {
        conditions.put("required", (obj) -> obj != null);
    }

    @Override
    public boolean isValidValue(Object value) {
        if (value instanceof Integer i) {
            return isValid(i);
        }
        return false;
    }

    public NumberSchema required() {
        this.required = true;
        return this;
    }

    public NumberSchema positive() {
        conditions.put(
                "positive",
                (obj) -> {
                    return obj > 0;
                });
        return this;
    }

    public NumberSchema range(int start, int end) {
        conditions.put(
                "range",
                (obj) -> {
                    return obj >= start && obj <= end;
                });
        return this;
    }
}
