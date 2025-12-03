package com.sms.servlet;

import com.sms.dao.StudentDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/delete-student")
public class DeleteStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            StudentDAO.deleteStudent(getServletContext(), id);
            resp.sendRedirect(req.getContextPath() + "/list-students");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
