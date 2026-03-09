package com.mncourse.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.mncourse.dao.CURDDAO;
import com.mncourse.entity.Course;

@WebServlet("/course")
public class CURDServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        CURDDAO dao = new CURDDAO();
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.delete(id);
            resp.sendRedirect("course");
            return;
        }

        if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            Course course = dao.getById(id);
            req.setAttribute("course", course);
        }
        req.setAttribute("courses", dao.findByName());
//        req.setAttribute("courses", dao.getAll());
        req.getRequestDispatcher("/WEB-INF/views/CURD.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	
    	req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        CURDDAO dao = new CURDDAO();
        String action = req.getParameter("action");

        Course c = new Course();

        if ("update".equals(action)) {
            String id = req.getParameter("id");
            if (id != null && !id.isEmpty()) {
                c.setIdKhoaHoc(Integer.parseInt(id));
            }
        }
        c.setIdGiangVien(1);

        String giaThangRaw = req.getParameter("giaThang");
        String giaNamRaw = req.getParameter("giaNam");

        if (giaThangRaw == null || giaNamRaw == null
                || giaThangRaw.isEmpty() || giaNamRaw.isEmpty()) {

            resp.sendRedirect("course");
            return;
        }

        c.setTenKH(req.getParameter("tenKH"));
        c.setGiaThang(Integer.parseInt(giaThangRaw));
        c.setGiaNam(Integer.parseInt(giaNamRaw));
        c.setHinhAnh(req.getParameter("hinhAnh"));
        c.setMoTa(req.getParameter("moTa"));

        if ("add".equals(action)) {
            dao.insert(c);
        }

        if ("update".equals(action)) {
            dao.update(c);
        }
        
        if ("input".equals(action)) {
            dao.findByName();
        }

        resp.sendRedirect("course");
    }

}
