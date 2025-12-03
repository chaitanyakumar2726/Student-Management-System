package com.sms.servlet;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/list-students")
public class ListStudentsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            List<Student> list = StudentDAO.getAllStudents(getServletContext());
            resp.setContentType("text/html;charset=UTF-8");
            String context = req.getContextPath();
            StringBuilder out = new StringBuilder();
            out.append("<!doctype html><html><head><meta charset='utf-8'><title>Students</title>")
               .append("<link rel='stylesheet' href='css/style.css'>")
               .append("</head><body>");
            out.append("<div class='container'>");
            out.append("<h1>Students</h1>");
            out.append("<p><a class='btn' href='index.html'>&larr; Home</a> <a class='btn' href='addStudent.html'>Add Student</a></p>");
            out.append("<table class='students'>");
            out.append("<tr><th>ID</th><th>Name</th><th>Email</th><th>Course</th><th>Actions</th></tr>");
            for (Student s : list) {
                out.append("<tr>")
                   .append("<td>").append(s.getId()).append("</td>")
                   .append("<td>").append(escapeHtml(s.getName())).append("</td>")
                   .append("<td>").append(escapeHtml(s.getEmail())).append("</td>")
                   .append("<td>").append(escapeHtml(s.getCourse())).append("</td>")
                   .append("<td>")
                   .append("<a class='smallbtn' href='edit-student?id=").append(s.getId()).append("'>Edit</a> ")
                   .append("<a class='smallbtn danger' href='#' onclick=\"confirmDelete(").append(s.getId()).append(")\">Delete</a>")
                   .append("</td>")
                   .append("</tr>");
            }
            out.append("</table>");
            out.append("</div>");
            out.append("<script src='js/app.js'></script>");
            out.append("</body></html>");
            resp.getWriter().write(out.toString());
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    // simple escaping
    private String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;")
                .replace("\"","&quot;").replace("'","&#x27;");
    }
}
