package servlets;

import entity.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import services.StudentService;

import java.io.IOException;

public class AddServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Student s = new Student();
        s.setId(Integer.parseInt(req.getParameter("id")));
        s.setName(req.getParameter("name"));
        s.setDept(req.getParameter("dept"));

        StudentService.addStudent(s);

        resp.getWriter().write("<h2>Student Added Successfully!</h2>");
    }
}

