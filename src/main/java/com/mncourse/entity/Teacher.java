package com.mncourse.entity; 

public class Teacher{
	private int IDGiangVien;
	private String TenGV;
	private String SoDienThoaiGV;
	private String EmailGV;
	private String MoTaGV;
	private String HinhAnhGV ;
	
	public Teacher() {
		super();
	}
	public Teacher(int iDGiangVien, String tenGV, String soDienThoaiGV, String emailGV, String moTaGV,String hinhAnhGV ) {
		super();
		IDGiangVien = iDGiangVien;
		TenGV = tenGV;
		SoDienThoaiGV = soDienThoaiGV;
		EmailGV = emailGV;
		MoTaGV = moTaGV;
		HinhAnhGV = hinhAnhGV ;
	}
	public String getHinhAnhGV() {
		return HinhAnhGV;
	}
	public void setHinhAnhGV(String hinhAnhGV) {
		HinhAnhGV = hinhAnhGV;
	}
	public int getIDGiangVien() {
		return IDGiangVien;
	}
	public void setIDGiangVien(int iDGiangVien) {
		IDGiangVien = iDGiangVien;
	}
	public String getTenGV() {
		return TenGV;
	}
	public void setTenGV(String tenGV) {
		TenGV = tenGV;
	}
	public String getSoDienThoaiGV() {
		return SoDienThoaiGV;
	}
	public void setSoDienThoaiGV(String soDienThoaiGV) {
		SoDienThoaiGV = soDienThoaiGV;
	}
	public String getEmailGV() {
		return EmailGV;
	}
	public void setEmailGV(String emailGV) {
		EmailGV = emailGV;
	}
	public String getMoTaGV() {
		return MoTaGV;
	}
	public void setMoTaGV(String moTaGV) {
		MoTaGV = moTaGV;
	}
	@Override
	public String toString() {
		return "Teacher [IDGiangVien=" + IDGiangVien + ", TenGV=" + TenGV + ", SoDienThoaiGV=" + SoDienThoaiGV
				+ ", EmailGV=" + EmailGV + ", MoTaGV=" + MoTaGV + "]";
	}
	
	
}