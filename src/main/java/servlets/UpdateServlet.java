package servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import services.StudentService;

import java.io.IOException;


public class UpdateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String department = req.getParameter("department");

        boolean result = StudentService.updateStudent(id, name, department);

        resp.setContentType("text/html");

        if (result) {
            resp.getWriter().println("<h2>Student Updated Successfully!</h2>");
        } else {
            resp.getWriter().println("<h2>No Student Found!</h2>");
        }
    }
}
