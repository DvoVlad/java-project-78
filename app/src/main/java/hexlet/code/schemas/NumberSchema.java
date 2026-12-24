package hexlet.code.schemas;

public class NumberSchema extends BaseSchema<Integer> {
    public NumberSchema required() {
        conditions.put("required", (obj) -> obj != null);
        return this;
    }

    public NumberSchema positive() {
        conditions.put(
                "positive",
                (obj) -> {
                    if (obj == null) {
                        return true;
                    }
                    return obj > 0;
                });
        return this;
    }

    public NumberSchema range(int start, int end) {
        conditions.put(
                "range",
                (obj) -> {
                    if (obj == null) {
                        return true;
                    }
                    return obj >= start && obj <= end;
                });
        return this;
    }
}
