package hexlet.code.schemas.conditions;

import java.util.Map;

public class MapSizeof implements Condition<Map<?, ?>> {
    private final int size;

    public MapSizeof(int size) {
        this.size = size;
    }

    public boolean check(Map<?, ?> obj) {
        if (obj == null) {
            return true;
        }
        return obj.size() == this.size;
    }
}
