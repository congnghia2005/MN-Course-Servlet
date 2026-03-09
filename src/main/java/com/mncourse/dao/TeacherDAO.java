package com.mncourse.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mncourse.context.DBcontext;
import com.mncourse.entity.Teacher;

public class TeacherDAO {
	Connection conn = null;
	PreparedStatement ps = null;
	ResultSet rs = null;
	
	public List<Teacher> getAllTeacher(){
		List<Teacher> list = new ArrayList<>();
		String query = "SELECT * FROM GIANGVIEN";
		try {
			conn = new DBcontext().getConnection();
			ps = conn.prepareStatement(query);
			rs = ps.executeQuery();
			while(rs.next()) {
				list.add(new Teacher(rs.getInt(1),
									rs.getString(2),
									rs.getString(3),
									rs.getString(4),
									rs.getString(5),
									rs.getString(6)));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public static void main(String[] args) {
		TeacherDAO dao = new TeacherDAO();
		List<Teacher> list = dao.getAllTeacher();
		
		for(Teacher o : list) {
			System.out.println(o);
		}
	}
}