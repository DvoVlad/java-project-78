package hexlet.code.schemas;

import java.util.Map;

public class MapSchema extends BaseSchema<Map<?, ?>> {
    @Override
    public boolean isValidValue(Object value) {
        if (value instanceof Map<?, ?> m) {
            return isValid(m);
        }
        return false;
    }

    public MapSchema required() {
        conditions.put("required", (obj) -> obj != null);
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
                    if (obj == null) {
                        return true;
                    }
                    if (obj.size() != schema.size()) {
                        return false;
                    }
                    for (var key : obj.keySet()) {
                        if (!schema.containsKey(key)) {
                            return false;
                        }
                    }
                    for (var pair : obj.entrySet()) {
                        var key = pair.getKey();
                        var value = pair.getValue();
                        if (!schema.get(key).isValidValue(value)) {
                            return false;
                        }
                    }
                    return true;
                });
        return this;
    }
}
