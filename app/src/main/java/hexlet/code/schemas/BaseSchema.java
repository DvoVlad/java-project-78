package hexlet.code.schemas;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Predicate;

public abstract class BaseSchema<T> {
    protected final Map<String, Predicate<T>> conditions = new LinkedHashMap<>();

    protected boolean required = false;

    public boolean isValid(T data) {
        if (!required) {
            if (!this.conditions.get("required").test(data)) {
                return true;
            }
        }
        for (var condition : this.conditions.values()) {
            if (!condition.test(data)) {
                return false;
            }
        }
        return true;
    }

    public abstract boolean isValidValue(Object value);
}
