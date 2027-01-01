package hexlet.code.schemas;

import java.util.Map;

public class MapSchema extends BaseSchema<Map<?, ?>> {
    public MapSchema() {
        conditions.put("required", (obj) -> obj != null);
    }

    @Override
    public boolean isValidValue(Object value) {
        if (value instanceof Map<?, ?> m) {
            return isValid(m);
        }
        return false;
    }

    public MapSchema required() {
        this.required = true;
        return this;
    }

    public MapSchema sizeof(int size) {
        conditions.put(
                "sizeof",
                (obj) -> {
                    return obj.size() == size;
                });
        return this;
    }

    public MapSchema shape(Map<?, ? extends BaseSchema<?>> schema) {
        conditions.put(
                "shape",
                (obj) -> {
                    if (obj.size() != schema.size()) {
                        return false;
                    }
                    for (var pair : obj.entrySet()) {
                        var key = pair.getKey();
                        var value = pair.getValue();

                        if (!schema.containsKey(key)) {
                            return false;
                        }

                        if (!schema.get(key).isValidValue(value)) {
                            return false;
                        }
                    }
                    return true;
                });
        return this;
    }
}
