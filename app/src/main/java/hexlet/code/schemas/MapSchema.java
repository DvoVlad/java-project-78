package hexlet.code.schemas;

import java.util.Map;

public class MapSchema extends BaseSchema<Map<?, ?>> {
    public MapSchema required() {
        conditions.put("required", (obj) -> obj != null);
        return this;
    }

    public MapSchema sizeof(int size) {
        conditions.put(
                "sizeof",
                (obj) -> {
                    if (obj == null) {
                        return true;
                    }
                    return obj.size() == size;
                });
        return this;
    }

    public MapSchema shape(Map<?, ? extends BaseSchema<?>> schema) {
        conditions.put(
                "shape",
                (obj) -> {
                    if (null == obj) {
                        return true;
                    }
                    if (obj.size() != schema.size()) {
                        return false;
                    }
                    boolean result = true;
                    for (var key : obj.keySet()) {
                        if (!schema.containsKey(key)) {
                            return false;
                        }
                    }
                    for (var pair : obj.entrySet()) {
                        var key = pair.getKey();
                        var value = pair.getValue();
                        if (schema.get(key) instanceof StringSchema resultSchema) {
                            if (value instanceof String resultValue) {
                                if (!resultSchema.isValid(resultValue)) {
                                    result = false;
                                }
                            } else {
                                result = false;
                            }
                        } else if (schema.get(key) instanceof NumberSchema resultSchema) {
                            if (value instanceof Integer resultValue) {
                                if (!resultSchema.isValid(resultValue)) {
                                    result = false;
                                }
                            } else {
                                result = false;
                            }
                        } else if (schema.get(key) instanceof MapSchema resultSchema) {
                            if (value instanceof Map<?, ?> resultValue) {
                                if (!resultSchema.isValid(resultValue)) {
                                    result = false;
                                }
                            } else {
                                result = false;
                            }
                        } else {
                            result = false;
                        }
                    }
                    return result;
                });
        return this;
    }
}
