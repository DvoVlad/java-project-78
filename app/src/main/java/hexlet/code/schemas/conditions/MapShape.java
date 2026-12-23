package hexlet.code.schemas.conditions;

import hexlet.code.schemas.BaseSchema;
import hexlet.code.schemas.MapSchema;
import hexlet.code.schemas.NumberSchema;
import hexlet.code.schemas.StringSchema;
import java.util.Map;

public class MapShape implements Condition<Map<?, ?>> {
    private final Map<?, ? extends BaseSchema<?>> schema;

    public MapShape(Map<?, ? extends BaseSchema<?>> schema) {
        this.schema = schema;
    }

    public boolean check(Map<?, ?> obj) {
        if (null == obj) {
            return true;
        }
        if (obj.size() != this.schema.size()) {
            return false;
        }
        boolean result = true;
        for (var key : obj.keySet()) {
            if (!this.schema.containsKey(key)) {
                return false;
            }
        }
        for (var pair : obj.entrySet()) {
            var key = pair.getKey();
            var value = pair.getValue();
            if (this.schema.get(key) instanceof StringSchema resultSchema) {
                if (value instanceof String resultValue) {
                    if (!resultSchema.isValid(resultValue)) {
                        result = false;
                    }
                } else {
                    result = false;
                }
            } else if (this.schema.get(key) instanceof NumberSchema resultSchema) {
                if (value instanceof Integer resultValue) {
                    if (!resultSchema.isValid(resultValue)) {
                        result = false;
                    }
                } else {
                    result = false;
                }
            } else if (this.schema.get(key) instanceof MapSchema resultSchema) {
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
    }
}
