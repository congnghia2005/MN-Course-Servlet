package com.mncourse.entity;

public class account {
	private int id;
	private String userName;
	private String tkEmail;
	private String sdt;
	private String mk;
	private String role;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getTkEmail() {
		return tkEmail;
	}
	public void setTkEmail(String tkEmail) {
		this.tkEmail = tkEmail;
	}
	public String getSdt() {
		return sdt;
	}
	public void setSdt(String sdt) {
		this.sdt = sdt;
	}
	public String getMk() {
		return mk;
	}
	public void setMk(String mk) {
		this.mk = mk;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public account(int id, String userName, String tkEmail, String sdt, String mk, String role) {
		super();
		this.id = id;
		this.userName = userName;
		this.tkEmail = tkEmail;
		this.sdt = sdt;
		this.mk = mk;
		this.role = role;
	}
	public account() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "account [id=" + id + ", userName=" + userName + ", tkEmail=" + tkEmail + ", sdt=" + sdt + ", mk=" + mk
				+ ", role=" + role + "]";
	}
	
	
}
