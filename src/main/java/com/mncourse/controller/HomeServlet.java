package com.mncourse.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mncourse.dao.DAO;
import com.mncourse.dao.TeacherDAO;
import com.mncourse.entity.Course;
import com.mncourse.entity.Teacher;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	response.setContentType("text/html;charset=UTF-8");

        DAO dao = new DAO();
        List<Course> list = dao.getAllCourse();
        
        TeacherDAO Tdao = new TeacherDAO();
        List<Teacher> listTDAO = Tdao.getAllTeacher();

        // gửi dữ liệu sang JSP
        request.setAttribute("courses", list);
        request.setAttribute("teacher", listTDAO);
        
        // forward sang trang JSP
        request.getRequestDispatcher("/WEB-INF/views/index.jsp")
               .forward(request, response);
    }

}