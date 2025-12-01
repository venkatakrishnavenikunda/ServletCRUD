package servlets;

import entity.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import services.StudentService;

import java.io.IOException;

public class DisplayServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id=Integer.parseInt(req.getParameter("id"));

        Student stu= StudentService.displayStudent(id);

        resp.setContentType("text/html");
        if(stu!=null){
            resp.getWriter().println("<h2>Student details:</h2>");
            resp.getWriter().println("ID:"+stu.getId()+"<br>");
            resp.getWriter().println("Name:"+stu.getName()+"<br>");
            resp.getWriter().println("Department:"+stu.getDept()+"<br>");
        }
        else{
            resp.getWriter().println("<h2> No Student Found with ID="+id+"</h2>");
        }
    }
}
