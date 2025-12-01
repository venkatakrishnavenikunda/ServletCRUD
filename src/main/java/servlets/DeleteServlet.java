package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import services.StudentService;
import java.io.IOException;

public class DeleteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        boolean deleted = StudentService.deleteStudent(id);

        resp.setContentType("text/html");

        if (deleted) {
            resp.getWriter().println("<h2>Student Deleted Successfully!</h2>");
        } else {
            resp.getWriter().println("<h2>No Student Found with ID = " + id + "</h2>");
        }
    }
}
