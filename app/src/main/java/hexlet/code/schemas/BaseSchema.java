package hexlet.code.schemas;

import hexlet.code.schemas.conditions.Condition;
import java.util.HashMap;
import java.util.Map;

public class BaseSchema<T> {
    protected final Map<String, Condition<T>> conditions = new HashMap<>();

    public boolean isValid(T data) {
        for (var condition : this.conditions.values()) {
            if (!condition.check(data)) {
                return false;
            }
        }
        return true;
    }
}
