package com.mncourse.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mncourse.context.DBcontext;
import com.mncourse.entity.Course;

public class DAO {
	Connection conn = null;
	PreparedStatement ps = null;
	ResultSet rs = null;
	
	public List<Course> getAllCourse(){
		List<Course> list = new ArrayList<>();
		String query = "SELECT * FROM KHOAHOC";
		try {
			conn = new DBcontext().getConnection();
			ps = conn.prepareStatement(query);
			rs = ps.executeQuery();
			while(rs.next()) {
				list.add(new Course(rs.getInt(1),
									rs.getInt(2),
									rs.getString(3),
									rs.getInt(4),
									rs.getInt(5),
									rs.getString(6),
									rs.getString(7)));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public static void main(String[] args) {
		DAO dao = new DAO();
		List<Course> list = dao.getAllCourse();
		
		for(Course o : list) {
			System.out.println(o);
		}
	}
}