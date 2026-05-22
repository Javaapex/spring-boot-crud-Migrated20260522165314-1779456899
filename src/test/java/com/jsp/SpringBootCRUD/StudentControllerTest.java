package com.jsp.SpringBootCRUD;

import com.jsp.SpringBootCRUD.Dto.ResponseStructure;
import com.jsp.SpringBootCRUD.Dto.Student;
import com.jsp.SpringBootCRUD.Service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    private Student student;
    private ResponseStructure<Student> studentResponse;
    private ResponseStructure<List<Student>> listResponse;
    private ResponseStructure<String> stringResponse;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(1);
        student.setName("John Doe");
        student.setMarks(85);

        studentResponse = new ResponseStructure<>();
        studentResponse.setStatus(200);
        studentResponse.setMessage("Success");
        studentResponse.setData(student);

        listResponse = new ResponseStructure<>();
        listResponse.setStatus(200);
        listResponse.setMessage("Success");
        listResponse.setData(Arrays.asList(student));

        stringResponse = new ResponseStructure<>();
        stringResponse.setStatus(200);
        stringResponse.setMessage("Deleted");
        stringResponse.setData("Student deleted successfully");
    }

    // ===================== saveStudent Tests =====================

    @Test
    void testSaveStudent_ReturnsResponseStructureWithStudent() {
        when(studentService.saveStudent(any(Student.class))).thenReturn(studentResponse);

        ResponseStructure<Student> result = studentController.saveStudent(student);

        assertNotNull(result);
        assertEquals(200, result.getStatus());
        assertEquals("Success", result.getMessage());
        assertNotNull(result.getData());
        assertEquals("John Doe", result.getData().getName());
        verify(studentService, times(1)).saveStudent(any(Student.class));
    }

    @Test
    void testSaveStudent_DelegatesCorrectlyToService() {
        Student newStudent = new Student();
        newStudent.setName("Jane Doe");
        newStudent.setMarks(90);

        ResponseStructure<Student> newResponse = new ResponseStructure<>();
        newResponse.setStatus(201);
        newResponse.setMessage("Created");
        newResponse.setData(newStudent);

        when(studentService.saveStudent(eq(newStudent))).thenReturn(newResponse);

        ResponseStructure<Student> result = studentController.saveStudent(newStudent);

        assertNotNull(result);
        assertEquals(201, result.getStatus());
        assertEquals("Created", result.getMessage());
        assertEquals("Jane Doe", result.getData().getName());
        assertEquals(90, result.getData().getMarks());
    }

    @Test
    void testSaveStudent_WithNullStudent_ServiceHandlesIt() {
        ResponseStructure<Student> nullResponse = new ResponseStructure<>();
        nullResponse.setStatus(400);
        nullResponse.setMessage("Bad Request");
        nullResponse.setData(null);

        when(studentService.saveStudent(null)).thenReturn(nullResponse);

        ResponseStructure<Student> result = studentController.saveStudent(null);

        assertNotNull(result);
        assertEquals(400, result.getStatus());
        assertNull(result.getData());
    }

    // ===================== getStudentById Tests =====================

    @Test
    void testGetStudentById_ReturnsCorrectStudent() {
        when(studentService.getStudentById(1)).thenReturn(studentResponse);

        ResponseStructure<Student> result = studentController.getStudentById(1);

        assertNotNull(result);
        assertEquals(200, result.getStatus());
        assertEquals("Success", result.getMessage());
        assertNotNull(result.getData());
        assertEquals(1, result.getData().getId());
        assertEquals("John Doe", result.getData().getName());
        verify(studentService, times(1)).getStudentById(1);
    }

    @Test
    void testGetStudentById_WithNonExistentId_ReturnsNotFound() {
        ResponseStructure<Student> notFoundResponse = new ResponseStructure<>();
        notFoundResponse.setStatus(404);
        notFoundResponse.setMessage("Not Found");
        notFoundResponse.setData(null);

        when(studentService.getStudentById(999)).thenReturn(notFoundResponse);

        ResponseStructure<Student> result = studentController.getStudentById(999);

        assertNotNull(result);
        assertEquals(404, result.getStatus());
        assertEquals("Not Found", result.getMessage());
        assertNull(result.getData());
    }

    @Test
    void testGetStudentById_WithZeroId_ServiceHandlesIt() {
        ResponseStructure<Student> zeroIdResponse = new ResponseStructure<>();
        zeroIdResponse.setStatus(400);
        zeroIdResponse.setMessage("Invalid ID");
        zeroIdResponse.setData(null);

        when(studentService.getStudentById(0)).thenReturn(zeroIdResponse);

        ResponseStructure<Student> result = studentController.getStudentById(0);

        assertNotNull(result);
        assertEquals(400, result.getStatus());
        assertEquals("Invalid ID", result.getMessage());
        verify(studentService, times(1)).getStudentById(0);
    }

    // ===================== getallStudent Tests =====================

    @Test
    void testGetAllStudent_ReturnsListOfStud