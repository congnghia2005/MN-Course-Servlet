package com.mncourse.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mncourse.dao.AccountDAO;
import com.mncourse.entity.account;

@WebServlet("/login")
public class loginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/login.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String userName = request.getParameter("userName");
        String mk = request.getParameter("mk");

        AccountDAO aDAO = new AccountDAO();
        account a = aDAO.login(userName, mk);
        
        if(a==null) {
        	request.setAttribute("mess", "Nhập sai!");
        	request.getRequestDispatcher("/WEB-INF/views/login.jsp")
            .forward(request, response);
        }
        else {
        	if ("ADMIN".equalsIgnoreCase(a.getRole())) {
                
        		response.sendRedirect("course");
            } else {
               
            	response.sendRedirect("home");
            }
		}
    }
}

