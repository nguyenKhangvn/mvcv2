package model;

import java.time.LocalDate;

public class TotNghiep {
    private SinhVien soCMND;
    private Truong maTruong;
    private Nganh maNganh;
    private String heTN;
    private LocalDate ngayTN;
    private String loaiTN;

    public TotNghiep(){}
    public TotNghiep(SinhVien soCMND, Truong maTruong, Nganh maNganh, String heTN, LocalDate ngayTN, String loaiTN) {
        this.soCMND = soCMND;
        this.maTruong = maTruong;
        this.maNganh = maNganh;
        this.heTN = heTN;
        this.ngayTN = ngayTN;
        this.loaiTN = loaiTN;
    }

    public SinhVien getSoCMND() {
        return soCMND;
    }

    public void setSoCMND(SinhVien soCMND) {
        this.soCMND = soCMND;
    }

    public Truong getMaTruong() {
        return maTruong;
    }

    public void setMaTruong(Truong maTruong) {
        this.maTruong = maTruong;
    }

    public Nganh getMaNganh() {
        return maNganh;
    }

    public void setMaNganh(Nganh maNganh) {
        this.maNganh = maNganh;
    }

    public String getHeTN() {
        return heTN;
    }

    public void setHeTN(String heTN) {
        this.heTN = heTN;
    }

    public LocalDate getNgayTN() {
        return ngayTN;
    }

    public void setNgayTN(LocalDate ngayTN) {
        this.ngayTN = ngayTN;
    }

    public String getLoaiTN() {
        return loaiTN;
    }

    public void setLoaiTN(String loaiTN) {
        this.loaiTN = loaiTN;
    }

    @Override
    public String toString() {
        return "TotNghiep{" +
                "soCMND=" + soCMND +
                ", maTruong=" + maTruong +
                ", maNganh=" + maNganh +
                ", heTN='" + heTN + '\'' +
                ", ngayTN=" + ngayTN +
                ", loaiTN='" + loaiTN + '\'' +
                '}';
    }
}
