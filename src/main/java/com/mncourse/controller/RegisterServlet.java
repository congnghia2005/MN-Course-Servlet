package com.mncourse.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mncourse.dao.AccountDAO;
import com.mncourse.entity.account;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/register.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String userName = request.getParameter("userName");
        String tkEmail  = request.getParameter("tkEmail");
        String sdt      = request.getParameter("sdt");
        String mk       = request.getParameter("mk");

        AccountDAO dao = new AccountDAO();

        account exist = dao.checkAccountByEmail(tkEmail);

        if (exist != null) {
            request.setAttribute("mess", "Email đã tồn tại!");
            request.getRequestDispatcher("/WEB-INF/views/register.jsp")
                   .forward(request, response);
            return;
        }

        boolean success = dao.register(userName, tkEmail, sdt, mk);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/login");
        } else {
            request.getRequestDispatcher("/WEB-INF/views/register.jsp")
                   .forward(request, response);
        }
    }

}

