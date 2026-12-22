package hexlet.code;

import java.util.HashMap;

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
    public void testStringSchemaAll() {
        var v = validator.string().required().minLength(5).contains("World");
        assertFalse(v.isValid(""));
        assertFalse(v.isValid(null));
        assertTrue(v.isValid("Hello World"));
        assertTrue(v.isValid("World"));
        assertFalse(v.isValid("world"));
        assertFalse(v.minLength(6).isValid("World"));
    }

    @Test
    public void testNumberSchema() {
        var v = validator.number();
        assertTrue(v.isValid(5));
        assertTrue(v.isValid(null));
    }

    @Test
    public void testNumberSchemaRequired() {
        var v = validator.number().required();
        assertTrue(v.isValid(5));
        assertFalse(v.isValid(null));
    }

    @Test
    public void testNumberSchemaRange() {
        var v = validator.number().range(5, 10);
        assertTrue(v.isValid(5));
        assertTrue(v.isValid(7));
        assertTrue(v.isValid(10));
        assertFalse(v.isValid(11));
        assertTrue(v.isValid(null));
    }

    @Test
    public void testNumberSchemaPositive() {
        var v = validator.number().positive();
        assertTrue(v.isValid(5));
        assertFalse(v.isValid(0));
        assertFalse(v.isValid(-5));
        assertTrue(v.isValid(null));
    }

    @Test
    public void testNumberSchemaAll() {
        var v = validator.number().required().positive().range(0, 5);
        assertFalse(v.isValid(6));
        assertTrue(v.isValid(5));
        assertTrue(v.isValid(4));
        assertFalse(v.isValid(0));
        assertFalse(v.isValid(null));
    }

    @Test
    public void testMapSchema() {
        var v = validator.map();
        assertTrue(v.isValid(null));
        assertTrue(v.isValid(new HashMap<String, String>()));
    }

    @Test
    public void testMapSchemaRequired() {
        var v = validator.map().required();
        assertFalse(v.isValid(null));
        assertTrue(v.isValid(new HashMap<String, String>()));
    }

    @Test
    public void testMapSchemaSizeof() {
        var v = validator.map().sizeof(2);
        assertTrue(v.isValid(null));
        assertFalse(v.isValid(new HashMap<String, String>()));
        var validMap = new HashMap<String, String>();
        validMap.put("test", "1");
        validMap.put("test2", "2");
        assertTrue(v.isValid(validMap));
    }

    @Test
    public void testMapSchemaAll() {
        var v = validator.map().required().sizeof(2);
        assertFalse(v.isValid(null));
        assertFalse(v.isValid(new HashMap<String, String>()));
        var validMap = new HashMap<String, String>();
        validMap.put("test", "1");
        validMap.put("test2", "2");
        assertTrue(v.isValid(validMap));
    }
}
