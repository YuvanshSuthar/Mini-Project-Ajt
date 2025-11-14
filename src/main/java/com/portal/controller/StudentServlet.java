package com.portal.controller;

import com.portal.dao.StudentDAO;
import com.portal.model.Student;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");

        Student student = new Student(name, email, course);
        StudentDAO dao = new StudentDAO();
        dao.saveStudent(student);

        RequestDispatcher rd = request.getRequestDispatcher("views/success.jsp");
        rd.forward(request, response);
    }
}
