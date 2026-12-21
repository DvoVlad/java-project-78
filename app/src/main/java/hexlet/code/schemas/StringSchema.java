package hexlet.code.schemas;

import hexlet.code.schemas.conditions.StringContains;
import hexlet.code.schemas.conditions.StringMinLength;
import hexlet.code.schemas.conditions.StringRequired;

public class StringSchema extends BaseSchema<String> {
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
}
