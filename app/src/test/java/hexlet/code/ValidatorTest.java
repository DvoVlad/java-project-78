package hexlet.code;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;

import hexlet.code.schemas.BaseSchema;
import java.util.HashMap;
import java.util.Map;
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

    @Test
    public void testMapSchemaShape() {
        Map<String, BaseSchema<String>> schemas = new HashMap<>();
        schemas.put("firstName", validator.string().required());
        schemas.put("lastName", validator.string().required().minLength(2));
        var v = validator.map().required().shape(schemas);
        var NotValidMap = new HashMap<String, String>();
        NotValidMap.put("firstName", "1");
        NotValidMap.put("lastName", "2");
        assertFalse(v.isValid(NotValidMap));
        NotValidMap.put("lastName", "22");
        assertTrue(v.isValid(NotValidMap));
        assertFalse(v.isValid(null));
    }

    @Test
    public void testMapSchemaShape2() {
        Map<String, BaseSchema<?>> schemas = new HashMap<>();
        schemas.put("firstName", validator.string().required());
        schemas.put("lastName", validator.string().required().minLength(2));
        schemas.put("passport", validator.number().required().positive());
        var v = validator.map().required().shape(schemas);
        var NotValidMap = new HashMap<String, Object>();
        NotValidMap.put("firstName", "1");
        NotValidMap.put("lastName", "22");
        assertFalse(v.isValid(NotValidMap));
        NotValidMap.put("passport", 100);
        assertTrue(v.isValid(NotValidMap));
        NotValidMap.put("passport", -100);
        assertFalse(v.isValid(NotValidMap));
    }

    @Test
    public void testMapSchemaShape3MissingField() {
        Map<String, BaseSchema<?>> schemas = new HashMap<>();
        schemas.put("firstName", validator.string().required());
        schemas.put("lastName", validator.string().required().minLength(2));
        schemas.put("passport", validator.number().required().positive());
        var v = validator.map().required().shape(schemas);
        var ValidMap = new HashMap<String, Object>();
        ValidMap.put("firstName", "1");
        ValidMap.put("lastName", "22");
        ValidMap.put("passport", 100);
        assertTrue(v.isValid(ValidMap));
        ValidMap.put("missing", "Test");
        assertFalse(v.isValid(ValidMap));
    }

    @Test
    public void testMapSchemaShape4NestedMap() {
        Map<String, BaseSchema<?>> schemas = new HashMap<>();
        schemas.put("firstName", validator.string().required());
        schemas.put("lastName", validator.string().required().minLength(2));
        schemas.put("data", validator.map().required().sizeof(2));
        var v = validator.map().required().shape(schemas);
        var ValidMap = new HashMap<String, Object>();
        ValidMap.put("firstName", "1");
        ValidMap.put("lastName", "22");
        var nestedMap = new HashMap<String, String>();
        nestedMap.put("data1", "somedata");
        nestedMap.put("data2", "somedata news");
        ValidMap.put("data", nestedMap);
        assertTrue(v.isValid(ValidMap));
        var nestedMapWrong = new HashMap<String, String>();
        nestedMapWrong.put("data1", "somedata");
        ValidMap.put("data", nestedMapWrong);
        assertFalse(v.isValid(ValidMap));
    }

    @Test
    public void testMapSchemaShape4() {
        Map<String, BaseSchema<?>> schemas = new HashMap<>();
        schemas.put("firstName", validator.string().required());
        schemas.put("lastName", validator.string().required().minLength(2));
        schemas.put("passport", validator.number().required().positive());
        var v = validator.map().required().shape(schemas);
        var NoValidMap = new HashMap<String, Object>();
        NoValidMap.put("firstName", "1");
        NoValidMap.put("lastName", "22");
        NoValidMap.put("pass", 100);
        assertFalse(v.isValid(NoValidMap));
    }

    @Test
    public void testMapSchemaShape5NotString() {
        Map<String, BaseSchema<?>> schemas = new HashMap<>();
        schemas.put("firstName", validator.string().required());
        var v = validator.map().required().shape(schemas);
        var NoValidMap = new HashMap<String, Integer>();
        NoValidMap.put("firstName", 1);
        assertFalse(v.isValid(NoValidMap));
    }

    @Test
    public void testMapSchemaShape5NotNumber() {
        Map<String, BaseSchema<?>> schemas = new HashMap<>();
        schemas.put("sum", validator.number().required());
        var v = validator.map().required().shape(schemas);
        var NoValidMap = new HashMap<String, String>();
        NoValidMap.put("sum", "1");
        assertFalse(v.isValid(NoValidMap));
    }

    @Test
    public void testMapSchemaShape5NotMap() {
        Map<String, BaseSchema<?>> schemas = new HashMap<>();
        schemas.put("data", validator.map().required());
        var v = validator.map().required().shape(schemas);
        var NoValidMap = new HashMap<String, String>();
        NoValidMap.put("data", "1");
        assertFalse(v.isValid(NoValidMap));
    }
}
