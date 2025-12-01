package servlets;

import entity.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import services.StudentService;
import java.io.IOException;
import java.util.List;

public class DisplayAllServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Student> students = StudentService.getAllStudents();

        resp.setContentType("text/html");

        resp.getWriter().println("<h2>All Students</h2>");

        if (students.isEmpty()) {
            resp.getWriter().println("<h3>No Students Found!</h3>");
        } else {
            for (Student s : students) {
                resp.getWriter().println("<p>");
                resp.getWriter().println("ID: " + s.getId() + "<br>");
                resp.getWriter().println("Name: " + s.getName() + "<br>");
                resp.getWriter().println("Department: " + s.getDept() + "<br>");
                resp.getWriter().println("--------------------------------<br>");
                resp.getWriter().println("</p>");
            }
        }
    }
}
