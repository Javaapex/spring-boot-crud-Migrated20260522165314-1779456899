package com.jsp.SpringBootCRUD;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student();
    }

    // Tests for getId() and setId()

    @Test
    void testSetIdAndGetId_positiveValue() {
        student.setId(42);
        assertEquals(42, student.getId());
    }

    @Test
    void testSetIdAndGetId_zeroValue() {
        student.setId(0);
        assertEquals(0, student.getId());
    }

    @Test
    void testSetIdAndGetId_negativeValue() {
        student.setId(-1);
        assertEquals(-1, student.getId());
    }

    @Test
    void testSetIdAndGetId_maxIntValue() {
        student.setId(Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, student.getId());
    }

    @Test
    void testSetIdAndGetId_minIntValue() {
        student.setId(Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, student.getId());
    }

    // Tests for getName() and setName()

    @Test
    void testSetNameAndGetName_normalString() {
        student.setName("Alice");
        assertEquals("Alice", student.getName());
    }

    @Test
    void testSetNameAndGetName_emptyString() {
        student.setName("");
        assertEquals("", student.getName());
    }

    @Test
    void testSetNameAndGetName_nullValue() {
        student.setName(null);
        assertNull(student.getName());
    }

    @Test
    void testSetNameAndGetName_whitespaceString() {
        student.setName("   ");
        assertEquals("   ", student.getName());
    }

    @Test
    void testSetNameAndGetName_longString() {
        String longName = "A".repeat(1000);
        student.setName(longName);
        assertEquals(longName, student.getName());
    }

    @Test
    void testSetNameAndGetName_specialCharacters() {
        student.setName("O'Brien-Smith Jr.");
        assertEquals("O'Brien-Smith Jr.", student.getName());
    }

    // Tests for getEmail() and setEmail()

    @Test
    void testSetEmailAndGetEmail_validEmail() {
        student.setEmail("alice@example.com");
        assertEquals("alice@example.com", student.getEmail());
    }

    @Test
    void testSetEmailAndGetEmail_emptyString() {
        student.setEmail("");
        assertEquals("", student.getEmail());
    }

    @Test
    void testSetEmailAndGetEmail_nullValue() {
        student.setEmail(null);
        assertNull(student.getEmail());
    }

    @Test
    void testSetEmailAndGetEmail_emailWithSubdomain() {
        student.setEmail("user@mail.university.edu");
        assertEquals("user@mail.university.edu", student.getEmail());
    }

    @Test
    void testSetEmailAndGetEmail_specialCharactersInEmail() {
        student.setEmail("user+tag@example.co.uk");
        assertEquals("user+tag@example.co.uk", student.getEmail());
    }

    // Tests for default state

    @Test
    void testDefaultId_isZero() {
        assertEquals(0, student.getId());
    }

    @Test
    void testDefaultName_isNull() {
        assertNull(student.getName());
    }

    @Test
    void testDefaultEmail_isNull() {
        assertNull(student.getEmail());
    }

    // Tests for multiple field interactions

    @Test
    void testSetAllFields_andVerifyEachIndependently() {
        student.setId(10);
        student.setName("Bob");
        student.setEmail("bob@test.com");

        assertEquals(10, student.getId());
        assertEquals("Bob", student.getName());
        assertEquals("bob@test.com", student.getEmail());
    }

    @Test
    void testOverwriteFields_updatesCorrectly() {
        student.setId(1);
        student.setName("Initial");
        student.setEmail("initial@test.com");

        student.setId(2);
        student.setName("Updated");
        student.setEmail("updated@test.com");

        assertEquals(2, student.getId());
        assertEquals("Updated", student.getName());
        assertEquals("updated@test.com", student.getEmail());
    }

    @Test
    void testSetNameDoesNotAffectEmail() {
        student.setEmail("original@test.com");
        student.setName("SomeName");
        assertEquals("original@test.com", student.getEmail());
    }

    @Test
    void testSetEmailDoesNotAffectName() {
        student.setName("OriginalName");
        student.setEmail("new@test.com");
        assertEquals("OriginalName", student.getName());
    }

    @Test
    void testSetIdDoesNotAffectNameOrEmail() {
        student.setName("TestName");
        student.setEmail("test@test.com");
        student.setId(99);

        assertEquals("TestName", student.getName());
        assertEquals("test@test.com", student.getEmail());
        assertEquals(99, student.getId());
    }

    @Test
    void testTwoStudentInstances_areIndependent() {
        Student student1 = new Student();
        Student student2 = new Student();

        student1.setId(1);
        student1.setName("Alice");
        student1.setEmail("alice@test.com");

        student2.setId(2);
        student2.setName("Bob");
        student2.setEmail("bob@test.com");

        assertEquals(1, student1.getId());
        assertEquals("