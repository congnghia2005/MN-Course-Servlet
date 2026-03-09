package com.mncourse.entity;

public class Course {

    private int idKhoaHoc;
    private int idGiangVien;
    private String tenKH;
    private int giaThang;
    private int giaNam;
    private String hinhAnh;
    private String moTa;

    public Course() {
    }

    public Course(int idKhoaHoc, int idGiangVien, String tenKH,
                  int giaThang, int giaNam, String hinhAnh, String moTa) {
        this.idKhoaHoc = idKhoaHoc;
        this.idGiangVien = idGiangVien;
        this.tenKH = tenKH;
        this.giaThang = giaThang;
        this.giaNam = giaNam;
        this.hinhAnh = hinhAnh;
        this.moTa = moTa;
    }

    public int getIdKhoaHoc() {
        return idKhoaHoc;
    }

    public void setIdKhoaHoc(int idKhoaHoc) {
        this.idKhoaHoc = idKhoaHoc;
    }

    public int getIdGiangVien() {
        return idGiangVien;
    }

    public void setIdGiangVien(int idGiangVien) {
        this.idGiangVien = idGiangVien;
    }

    public String getTenKH() {
        return tenKH;
    }

    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }

    public int getGiaThang() {
        return giaThang;
    }

    public void setGiaThang(int giaThang) {
        this.giaThang = giaThang;
    }

    public int getGiaNam() {
        return giaNam;
    }

    public void setGiaNam(int giaNam) {
        this.giaNam = giaNam;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    @Override
    public String toString() {
        return "Course [idKhoaHoc=" + idKhoaHoc +
                ", tenKH=" + tenKH +
                ", giaThang=" + giaThang +
                ", giaNam=" + giaNam +
                ", hinhAnh=" + hinhAnh +
                ", moTa=" + moTa + "]";
    }
}
