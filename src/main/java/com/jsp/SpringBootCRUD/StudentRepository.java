package com.jsp.SpringBootCRUD;

/**
 * Migrated to Java 17 by Java Migration Accelerator
 * Original location: StudentRepository.java
 * Package: com.jsp.SpringBootCRUD
 */


import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.SpringBootCRUD.Dto.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}