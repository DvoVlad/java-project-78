package hexlet.code;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class ValidatorTest {
    private static Validator validator;

    @BeforeAll
    public static void prepareValidator() {
        validator = new Validator();
    }

    @Test
    public void testStringSchema() {
        var v = validator.string();
        assertTrue(v.isValid(""));
        assertTrue(v.isValid(null));
        assertTrue(v.isValid("Hello World"));
    }

    @Test
    public void testStringSchemaRequired() {
        var v = validator.string().required();
        assertFalse(v.isValid(""));
        assertFalse(v.isValid(null));
        assertTrue(v.isValid("Hello"));
    }

    @Test
    public void testStringSchemaMinLength() {
        var v = validator.string().minLength(3);
        assertTrue(v.isValid(null));
        assertTrue(v.isValid(""));
        assertTrue(v.isValid("Hello"));
        assertFalse(v.isValid("Hi"));
    }

    @Test
    public void testStringSchemaContains() {
        var v = validator.string().contains("World");
        assertTrue(v.isValid(null));
        assertTrue(v.isValid(""));
        assertTrue(v.isValid("Hello World"));
        assertFalse(v.isValid("Hello W"));
    }

    @Test
    public void testStringAll() {
        var v = validator.string().required().minLength(5).contains("World");
        assertFalse(v.isValid(""));
        assertFalse(v.isValid(null));
        assertTrue(v.isValid("Hello World"));
        assertTrue(v.isValid("World"));
        assertFalse(v.isValid("world"));
        assertFalse(v.minLength(6).isValid("World"));
    }
}
