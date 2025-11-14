package com.portal.controller;

import com.portal.model.Student;
import com.portal.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;
import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public ModelAndView listStudents() {
        List<Student> students = studentService.getAllStudents();
        ModelAndView mav = new ModelAndView("students");
        mav.addObject("students", students);
        return mav;
    }
}
