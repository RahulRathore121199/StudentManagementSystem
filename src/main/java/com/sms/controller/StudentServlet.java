package com.sms.controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

@WebServlet("/")
public class StudentServlet extends HttpServlet {

    private StudentDAO dao;

    public void init() {
        dao = new StudentDAO();
    }

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getServletPath();

        try {

            switch (action) {

            case "/new":
                request.getRequestDispatcher("student-form.jsp")
                        .forward(request, response);
                break;

            case "/insert":

                Student s = new Student();

                s.setStdName(request.getParameter("name"));
                s.setStdEmail(request.getParameter("email"));
                s.setStdMobile(request.getParameter("mobile"));
                s.setStdAddress(request.getParameter("address"));
                s.setStdCourse(request.getParameter("course"));

                dao.insertStudent(s);

                response.sendRedirect("list");
                break;

            case "/delete":

                dao.deleteStudent(
                        Integer.parseInt(
                                request.getParameter("id")));

                response.sendRedirect("list");
                break;

            case "/edit":

                Student student =
                        dao.selectStudent(
                                Integer.parseInt(
                                        request.getParameter("id")));

                request.setAttribute("student", student);

                request.getRequestDispatcher("student-form.jsp")
                        .forward(request, response);

                break;

            case "/update":

                Student st = new Student();

                st.setStdId(
                        Integer.parseInt(
                                request.getParameter("id")));

                st.setStdName(request.getParameter("name"));
                st.setStdEmail(request.getParameter("email"));
                st.setStdMobile(request.getParameter("mobile"));
                st.setStdAddress(request.getParameter("address"));
                st.setStdCourse(request.getParameter("course"));

                dao.updateStudent(st);

                response.sendRedirect("list");

                break;

            default:

                List<Student> list = dao.selectAllStudents();

                request.setAttribute("listStudent", list);

                request.getRequestDispatcher("student-list.jsp")
                        .forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        doGet(req, resp);
    }

    @PostMapping("/login")
    public String login() {
        return "Login Successful";
    }
}

