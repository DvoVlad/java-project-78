package hexlet.code.schemas.conditions;

import java.util.Map;

public class MapRequired implements Condition<Map<?, ?>> {
    public boolean check(Map<?, ?> obj) {
        return obj != null;
    }
}
