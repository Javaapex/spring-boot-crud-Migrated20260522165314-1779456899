package com.jsp.SpringBootCRUD;

import com.jsp.SpringBootCRUD.Dao.StudentDao;
import com.jsp.SpringBootCRUD.Dto.ResponseStructure;
import com.jsp.SpringBootCRUD.Dto.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentDao studentDao;

    @InjectMocks
    private StudentService studentService;

    private Student sampleStudent;

    @BeforeEach
    void setUp() {
        sampleStudent = new Student();
        sampleStudent.setId(1);
        sampleStudent.setName("John Doe");
    }

    // ===================== saveStudent tests =====================

    @Test
    void saveStudent_WhenDaoReturnsStudent_ShouldReturnCreatedStatus() {
        when(studentDao.saveStudent(any(Student.class))).thenReturn(sampleStudent);

        ResponseStructure<Student> response = studentService.saveStudent(sampleStudent);

        assertNotNull(response);
        assertEquals(HttpStatus.CREATED.value(), response.getStatusCode());
        assertEquals("Student saved successfully", response.getMessage());
        assertEquals(sampleStudent, response.getData());
        verify(studentDao, times(1)).saveStudent(sampleStudent);
    }

    @Test
    void saveStudent_WhenDaoReturnsNull_ShouldReturnInternalServerErrorStatus() {
        when(studentDao.saveStudent(any(Student.class))).thenReturn(null);

        ResponseStructure<Student> response = studentService.saveStudent(sampleStudent);

        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), response.getStatusCode());
        assertEquals("Student has failed to save", response.getMessage());
        assertNull(response.getData());
        verify(studentDao, times(1)).saveStudent(sampleStudent);
    }

    @Test
    void saveStudent_WhenCalledWithNewStudent_ShouldDelegateToDao() {
        Student newStudent = new Student();
        newStudent.setName("Jane Doe");
        when(studentDao.saveStudent(newStudent)).thenReturn(newStudent);

        ResponseStructure<Student> response = studentService.saveStudent(newStudent);

        assertNotNull(response);
        assertEquals(HttpStatus.CREATED.value(), response.getStatusCode());
        assertEquals(newStudent, response.getData());
    }

    // ===================== getStudentById tests =====================

    @Test
    void getStudentById_WhenStudentExists_ShouldReturnOkStatus() {
        when(studentDao.getStudentById(1)).thenReturn(sampleStudent);

        ResponseStructure<Student> response = studentService.getStudentById(1);

        assertNotNull(response);
        assertEquals(HttpStatus.OK.value(), response.getStatusCode());
        assertEquals("Student retrieved successfully", response.getMessage());
        assertEquals(sampleStudent, response.getData());
        verify(studentDao, times(1)).getStudentById(1);
    }

    @Test
    void getStudentById_WhenStudentDoesNotExist_ShouldReturnNotFoundStatus() {
        when(studentDao.getStudentById(99)).thenReturn(null);

        ResponseStructure<Student> response = studentService.getStudentById(99);

        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND.value(), response.getStatusCode());
        assertEquals("Student not found", response.getMessage());
        assertNull(response.getData());
        verify(studentDao, times(1)).getStudentById(99);
    }

    @Test
    void getStudentById_WhenCalledWithZeroId_ShouldReturnNotFoundIfDaoReturnsNull() {
        when(studentDao.getStudentById(0)).thenReturn(null);

        ResponseStructure<Student> response = studentService.getStudentById(0);

        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND.value(), response.getStatusCode());
        assertNull(response.getData());
    }

    // ===================== getAllStudent tests =====================

    @Test
    void getAllStudent_WhenStudentsExist_ShouldReturnOkStatusWithList() {
        List<Student> students = Arrays.asList(sampleStudent, new Student());
        when(studentDao.getAllStudent()).thenReturn(students);

        ResponseStructure<List<Student>> response = studentService.getAllStudent();

        assertNotNull(response);
        assertEquals(HttpStatus.OK.value(), response.getStatusCode());
        assertEquals("Students retrieved successfully", response.getMessage());
        assertEquals(students, response.getData());
        assertEquals(2, response.getData().size());
        verify(studentDao, times(1)).getAllStudent();
    }

    @Test
    void getAllStudent_WhenNoStudentsExist_ShouldReturnOkStatusWithEmptyList() {
        when(studentDao.getAllStudent()).thenReturn(Collections.emptyList());

        ResponseStructure<List<Student>> response = studentService.getAllStudent();

        assertNotNull(response);
        assertEquals(HttpStatus.OK.value(), response.getStatusCode());
        assertEquals("Students retrieved successfully", response.getMessage());
        assertNotNull(response.getData());
        assertTrue(response.getData().isEmpty());
    }

    @Test
    void getAllStudent_WhenDaoRetur