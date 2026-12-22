package hexlet.code.schemas;

import hexlet.code.schemas.conditions.MapRequired;
import hexlet.code.schemas.conditions.MapShape;
import hexlet.code.schemas.conditions.MapSizeof;
import java.util.Map;

public class MapSchema extends BaseSchema<Map<?, ?>> {
    public MapSchema required() {
        conditions.put("required", new MapRequired());
        return this;
    }

    public MapSchema sizeof(int size) {
        conditions.put("sizeof", new MapSizeof(size));
        return this;
    }

    public MapSchema shape(Map<?, ? extends BaseSchema<?>> schema) {
        conditions.put("shape", new MapShape(schema));
        return this;
    }
}
