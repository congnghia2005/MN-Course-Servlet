package com.mncourse.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mncourse.context.DBcontext;
import com.mncourse.entity.Course;
import com.mncourse.entity.account;

public class AccountDAO {
	Connection conn = null;
	PreparedStatement ps = null;
	ResultSet rs = null;
	
	public account login(String userName,String mk) {
		String query = "SELECT * FROM HOCVIEN\r\n"
				+ "WHERE HoVaTenHV = ?\n"
				+ "AND [Password] = ?";
		try {
			conn = new DBcontext().getConnection();
			ps = conn.prepareStatement(query);
			ps.setString(1, userName);
			ps.setString(2, mk);
			rs = ps.executeQuery();
			
			while(rs.next()) {
				return new account(
						rs.getInt(1),						
						rs.getString(2),
						rs.getString(3),
						rs.getString(4),
						rs.getString(5),
						rs.getString(6));
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}
	
	public account checkAccountByEmail(String email) {
	    String sql = "SELECT * FROM HOCVIEN WHERE EmailHV = ?";
	    try {
	        conn = new DBcontext().getConnection();
	        ps = conn.prepareStatement(sql);
	        ps.setString(1, email);
	        rs = ps.executeQuery();

	        if (rs.next()) {
	            return new account(
	                rs.getInt("IDHocVien"),
	                rs.getString("HoVaTenHV"),
	                rs.getString("EmailHV"),
	                rs.getString("SoDienThoaiHV"),
	                rs.getString("Password"),
	                rs.getString("role")
	            );
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}

	
	
	public boolean register(String userName, String tkEmail, String sdt, String mk) {
	    String sql = "INSERT INTO HOCVIEN(HoVaTenHV, EmailHV, SoDienThoaiHV, [Password]) "
	               + "VALUES (?, ?, ?, ?)";

	    try {
	        conn = new DBcontext().getConnection();
	        ps = conn.prepareStatement(sql);

	        ps.setString(1, userName);
	        ps.setString(2, tkEmail);
	        ps.setString(3, sdt);
	        ps.setString(4, mk);

	        return ps.executeUpdate() > 0;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}


}