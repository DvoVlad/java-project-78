package hexlet.code.schemas;

public class StringSchema extends BaseSchema<String> {
    public StringSchema required() {
        conditions.put("required", (obj) -> obj != null && !obj.isEmpty());
        return this;
    }

    public StringSchema minLength(int size) {
        conditions.put(
                "minLength",
                (obj) -> {
                    if (obj == null || obj.isEmpty()) {
                        return true;
                    }
                    return obj.length() >= size;
                });
        return this;
    }

    public StringSchema contains(String contain) {
        conditions.put(
                "contains",
                (obj) -> {
                    if (obj == null || obj.isEmpty()) {
                        return true;
                    }
                    return obj.contains(contain);
                });
        return this;
    }
}
