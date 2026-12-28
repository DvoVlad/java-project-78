package hexlet.code.schemas;

public class NumberSchema extends BaseSchema<Integer> {
    @Override
    public boolean isValidValue(Object value) {
        if (value instanceof Integer i) {
            return isValid(i);
        }
        return false;
    }

    public NumberSchema required() {
        conditions.put("required", (obj) -> !isEmptyData(obj));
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
