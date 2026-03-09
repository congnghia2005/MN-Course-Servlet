package com.mncourse.controller;

import com.mncourse.context.DBcontext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;

@WebServlet("/test-db")
public class TestDBServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain; charset=UTF-8");

        Connection conn = DBcontext.getConnection();

        if (conn != null) {
            response.getWriter().println("KẾT NỐI SQL SERVER THÀNH CÔNG");
        } else {
            response.getWriter().println("KẾT NỐI SQL SERVER THẤT BẠI");
        }
    }
}
