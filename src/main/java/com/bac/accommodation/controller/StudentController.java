package com.bac.accommodation.controller;

import com.bac.accommodation.dao.StudentDAO;
import com.bac.accommodation.model.Student;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/student")
public class StudentController extends HttpServlet {
    private StudentDAO dao;

    @Override
    public void init() {
        dao = new StudentDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Student s = new Student(
                request.getParameter("studentId"),
                request.getParameter("firstName"),
                request.getParameter("lastName"),
                request.getParameter("gender"),
                request.getParameter("nextOfKin"),
                request.getParameter("contact"),
                request.getParameter("physicalAddress"),
                request.getParameter("postalAddress"),
                request.getParameter("programme")
        );

        boolean success = dao.insertStudent(s);
        List<Student> students = dao.getAllStudents();

        request.setAttribute("flash", success ? "Record added successfully." : "Adding record failed.");
        request.setAttribute("students", students);

        RequestDispatcher rd = request.getRequestDispatcher("list.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Student> students = dao.getAllStudents();
        request.setAttribute("students", students);
        RequestDispatcher rd = request.getRequestDispatcher("list.jsp");
        rd.forward(request, response);
    }
}

