package com.portal.service;

import com.portal.dao.StudentDAO;
import com.portal.model.Student;
import java.util.List;

public class StudentService {

    private StudentDAO studentDAO;

    // Constructor
    public StudentService() {
        this.studentDAO = new StudentDAO();
    }

    // Save a new student
    public void saveStudent(Student student) {
        studentDAO.saveStudent(student);
    }

    // Get a student by ID
    public Student getStudentById(Long id) {
        return studentDAO.getStudentById(id);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    // Delete a student
    public void deleteStudent(Long id) {
        studentDAO.deleteStudent(id);
    }
}
