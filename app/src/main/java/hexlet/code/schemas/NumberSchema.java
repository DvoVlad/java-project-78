package hexlet.code.schemas;

import hexlet.code.schemas.conditions.NumberInRange;
import hexlet.code.schemas.conditions.NumberIsPositive;
import hexlet.code.schemas.conditions.NumberRequired;

public class NumberSchema extends BaseSchema<Integer> {
    public NumberSchema required() {
        conditions.put("required", new NumberRequired());
        return this;
    }

    public NumberSchema positive() {
        conditions.put("positive", new NumberIsPositive());
        return this;
    }

    public NumberSchema range(int start, int end) {
        conditions.put("range", new NumberInRange(start, end));
        return this;
    }
}
