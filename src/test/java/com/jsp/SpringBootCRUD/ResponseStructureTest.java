package com.jsp.SpringBootCRUD;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ResponseStructureTest {

    private ResponseStructure<String> stringResponse;
    private ResponseStructure<Integer> intResponse;
    private ResponseStructure<Object> objectResponse;

    @BeforeEach
    void setUp() {
        stringResponse = new ResponseStructure<>();
        intResponse = new ResponseStructure<>();
        objectResponse = new ResponseStructure<>();
    }

    // ---- statusCode tests ----

    @Test
    void testSetAndGetStatusCode_positiveValue() {
        stringResponse.setStatusCode(200);
        assertEquals(200, stringResponse.getStatusCode());
    }

    @Test
    void testSetAndGetStatusCode_negativeValue() {
        stringResponse.setStatusCode(-1);
        assertEquals(-1, stringResponse.getStatusCode());
    }

    @Test
    void testSetAndGetStatusCode_zero() {
        stringResponse.setStatusCode(0);
        assertEquals(0, stringResponse.getStatusCode());
    }

    @Test
    void testSetAndGetStatusCode_largeValue() {
        stringResponse.setStatusCode(Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, stringResponse.getStatusCode());
    }

    @Test
    void testSetAndGetStatusCode_minValue() {
        stringResponse.setStatusCode(Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, stringResponse.getStatusCode());
    }

    @Test
    void testStatusCode_defaultIsZero() {
        ResponseStructure<String> fresh = new ResponseStructure<>();
        assertEquals(0, fresh.getStatusCode());
    }

    // ---- message tests ----

    @Test
    void testSetAndGetMessage_normalString() {
        stringResponse.setMessage("Success");
        assertEquals("Success", stringResponse.getMessage());
    }

    @Test
    void testSetAndGetMessage_nullValue() {
        stringResponse.setMessage(null);
        assertNull(stringResponse.getMessage());
    }

    @Test
    void testSetAndGetMessage_emptyString() {
        stringResponse.setMessage("");
        assertEquals("", stringResponse.getMessage());
    }

    @Test
    void testSetAndGetMessage_whitespaceString() {
        stringResponse.setMessage("   ");
        assertEquals("   ", stringResponse.getMessage());
    }

    @Test
    void testSetAndGetMessage_longString() {
        String longMsg = "A".repeat(10000);
        stringResponse.setMessage(longMsg);
        assertEquals(longMsg, stringResponse.getMessage());
        assertEquals(10000, stringResponse.getMessage().length());
    }

    @Test
    void testMessage_defaultIsNull() {
        ResponseStructure<String> fresh = new ResponseStructure<>();
        assertNull(fresh.getMessage());
    }

    @Test
    void testSetMessage_overwritesPreviousValue() {
        stringResponse.setMessage("First");
        stringResponse.setMessage("Second");
        assertEquals("Second", stringResponse.getMessage());
    }

    // ---- data tests (String generic) ----

    @Test
    void testSetAndGetData_stringType() {
        stringResponse.setData("Hello World");
        assertEquals("Hello World", stringResponse.getData());
    }

    @Test
    void testSetAndGetData_nullData() {
        stringResponse.setData(null);
        assertNull(stringResponse.getData());
    }

    @Test
    void testSetAndGetData_emptyString() {
        stringResponse.setData("");
        assertEquals("", stringResponse.getData());
    }

    @Test
    void testData_defaultIsNull() {
        ResponseStructure<String> fresh = new ResponseStructure<>();
        assertNull(fresh.getData());
    }

    @Test
    void testSetData_overwritesPreviousValue() {
        stringResponse.setData("First");
        stringResponse.setData("Second");
        assertEquals("Second", stringResponse.getData());
    }

    // ---- data tests (Integer generic) ----

    @Test
    void testSetAndGetData_integerType() {
        intResponse.setData(42);
        assertEquals(42, intResponse.getData());
    }

    @Test
    void testSetAndGetData_integerZero() {
        intResponse.setData(0);
        assertEquals(0, intResponse.getData());
    }

    @Test
    void testSetAndGetData_integerNegative() {
        intResponse.setData(-100);
        assertEquals(-100, intResponse.getData());
    }

    // ---- data tests (List generic) ----

    @Test
    void testSetAndGetData_listType() {
        ResponseStructure<List<String>> listResponse = new ResponseStructure<>();
        List<String> items = Arrays.asList("a", "b", "c");
        listResponse.setData(items);
        assertNotNull(listResponse.getData());
        assertEquals(3, listResponse.getData().size());
        assertEquals("a", listResponse.getData().get(0));
        assertEquals("b", listResponse.getData().get(1));
        assertEquals("c", listResponse.getData().get(2));
    }

    @Test
    void testSetAndGetData_emptyList() {
        ResponseStructure<List<String>> listResponse = new ResponseStructure<>();
        List<String> emptyList = List.of();
        listResponse.setData(emptyList);
        assertNotNull(listResponse.getData());
        assertTrue(listResponse.getData().isEmpty());
    }

    // ---- data tests (custom object generic) ----

    @Test
    void testSetAndGetData_customObject() {
        ResponseStructure<SampleData> customResponse = new ResponseStructure<>();
        SampleData sample = new SampleData("test", 99);
        customResponse.setData(sample);
        assertNotNull(customResponse.getData());
        assertEquals("test