package com.mncourse.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mncourse.context.DBcontext;
import com.mncourse.entity.Course;

public class CURDDAO {

    Connection conn;
    PreparedStatement ps;
    ResultSet rs;

    // READ
    public List<Course> getAll() {
    	//lấy danh sách sản phẩm 
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM KHOAHOC";
        try {
            conn = new DBcontext().getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Course(
                        rs.getInt("IDKhoaHoc"),
                        rs.getInt("IDGiangVien"),
                        rs.getString("TenKH"),
                        rs.getInt("GiaThang"),
                        rs.getInt("GiaNam"),
                        rs.getString("HinhAnh"),
                        rs.getString("MoTa")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // CREATE
    public void insert(Course c) {
        String sql = """
            INSERT INTO KHOAHOC
            (IDGiangVien, TenKH, GiaThang, GiaNam, HinhAnh, MoTa)
            VALUES (?,?,?,?,?,?)
        """;
        try {
            conn = new DBcontext().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, c.getIdGiangVien());
            ps.setString(2, c.getTenKH());
            ps.setInt(3, c.getGiaThang());
            ps.setInt(4, c.getGiaNam());
            ps.setString(5, c.getHinhAnh());
            ps.setString(6, c.getMoTa());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int id) {
        try {
            conn = new DBcontext().getConnection();
            ps = conn.prepareStatement(
                "DELETE FROM KHOAHOC WHERE IDKhoaHoc=?");
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // FIND BY ID
    public Course getById(int id) {
        String sql = "SELECT * FROM KHOAHOC WHERE IDKhoaHoc=?";
        try {
            conn = new DBcontext().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new Course(
                        rs.getInt("IDKhoaHoc"),
                        rs.getInt("IDGiangVien"),
                        rs.getString("TenKH"),
                        rs.getInt("GiaThang"),
                        rs.getInt("GiaNam"),
                        rs.getString("HinhAnh"),
                        rs.getString("MoTa")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // UPDATE
    public void update(Course c) {
        String sql = """
            UPDATE KHOAHOC
            SET TenKH=?, GiaThang=?, GiaNam=?, HinhAnh=?, MoTa=?
            WHERE IDKhoaHoc=?
        """;
        try {
            conn = new DBcontext().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, c.getTenKH());
            ps.setInt(2, c.getGiaThang());
            ps.setInt(3, c.getGiaNam());
            ps.setString(4, c.getHinhAnh());
            ps.setString(5, c.getMoTa());
            ps.setInt(6, c.getIdKhoaHoc());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public Course findByame() {
        String sql = "SELECT * FROM KHOAHOC\r\n"
        		+ "WHERE TenKH LIKE '%?%';";
        try {
            conn = new DBcontext().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new Course(
                        rs.getInt("IDKhoaHoc"),
                        rs.getInt("IDGiangVien"),
                        rs.getString("TenKH"),
                        rs.getInt("GiaThang"),
                        rs.getInt("GiaNam"),
                        rs.getString("HinhAnh"),
                        rs.getString("MoTa")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    
    public List<Course> findByName() {
    	//lấy danh sách sản phẩm 
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM KHOAHOC\r\n"
        		+ "WHERE TenKH LIKE '%?%';";
        try {
            conn = new DBcontext().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Course(
                        rs.getInt("IDKhoaHoc"),
                        rs.getInt("IDGiangVien"),
                        rs.getString("TenKH"),
                        rs.getInt("GiaThang"),
                        rs.getInt("GiaNam"),
                        rs.getString("HinhAnh"),
                        rs.getString("MoTa")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
