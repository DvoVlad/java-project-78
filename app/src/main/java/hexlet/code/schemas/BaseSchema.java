package hexlet.code.schemas;

import java.util.function.Predicate;
import java.util.HashMap;
import java.util.Map;

public abstract class BaseSchema<T> {
    protected final Map<String, Predicate<T>> conditions = new HashMap<>();

    protected boolean isEmptyData(T obj) {
        return obj == null;
    }

    public boolean isValid(T data) {
        for (var pair : this.conditions.entrySet()) {
            var condition = pair.getValue();
            if (!pair.getKey().equals("required")) {
                if (!isEmptyData(data)) {
                    if (!condition.test(data)) {
                        return false;
                    }
                }
            } else {
                if (!condition.test(data)) {
                    return false;
                }
            }
        }
        return true;
    }

    public abstract boolean isValidValue(Object value);
}
