package hexlet.code.schemas;

import hexlet.code.schemas.conditions.Condition;
import hexlet.code.schemas.conditions.StringContains;
import hexlet.code.schemas.conditions.StringMinLength;
import hexlet.code.schemas.conditions.StringRequired;
import java.util.HashMap;
import java.util.Map;

public class StringSchema {
    private final Map<String, Condition<String>> conditions = new HashMap<>();

    public StringSchema required() {
        conditions.put("required", new StringRequired());
        return this;
    }

    public StringSchema minLength(int size) {
        conditions.put("minLength", new StringMinLength(size));
        return this;
    }

    public StringSchema contains(String contain) {
        conditions.put("contains", new StringContains(contain));
        return this;
    }

    public boolean isValid(String text) {
        for (var condition : this.conditions.values()) {
            if (!condition.check(text)) {
                return false;
            }
        }
        return true;
    }
}
