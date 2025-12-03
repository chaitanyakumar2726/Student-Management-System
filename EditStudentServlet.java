package com.sms.servlet;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/edit-student")
public class EditStudentServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String idStr = req.getParameter("id");
            if (idStr == null) {
                resp.sendRedirect(req.getContextPath() + "/list-students");
                return;
            }
            int id = Integer.parseInt(idStr);
            Student s = StudentDAO.getStudentById(getServletContext(), id);
            if (s == null) {
                resp.sendRedirect(req.getContextPath() + "/list-students");
                return;
            }

            resp.setContentType("text/html;charset=UTF-8");
            StringBuilder out = new StringBuilder();
            out.append("<!doctype html><html><head><meta charset='utf-8'><title>Edit Student</title>")
               .append("<link rel='stylesheet' href='css/style.css'>")
               .append("</head><body>");
            out.append("<div class='container'>");
            out.append("<h1>Edit Student</h1>");
            out.append("<form method='post' action='update-student'>");
            out.append("<input type='hidden' name='id' value='").append(s.getId()).append("'>");
            out.append("<label>Name</label><input required name='name' value='").append(escapeHtmlAttr(s.getName())).append("'>");
            out.append("<label>Email</label><input name='email' value='").append(escapeHtmlAttr(s.getEmail())).append("'>");
            out.append("<label>Course</label><input name='course' value='").append(escapeHtmlAttr(s.getCourse())).append("'>");
            out.append("<button type='submit' class='btn'>Update</button>");
            out.append("<a class='btn' href='list-students'>Cancel</a>");
            out.append("</form></div>");
            out.append("</body></html>");
            resp.getWriter().write(out.toString());
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private String escapeHtmlAttr(String s) {
        if (s == null) return "";
        return s.replace("&","&amp;").replace("\"","&quot;").replace("<","&lt;");
    }
}
