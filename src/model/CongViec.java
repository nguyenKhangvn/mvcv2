package model;

import java.time.LocalDate;

public class CongViec {
    private SinhVien soCMND;
    private LocalDate ngayVaoCT;
    private Nganh maNganh;
    private String tenCongViec;
    private String tenCongTy;
    private String diaChiCongTy;
    private LocalDate thoiGianLamViec;

    public CongViec() {}
    public CongViec(SinhVien soCMND, LocalDate ngayVaoCT, Nganh maNganh, String tenCongViec, String tenCongTy, String diaChiCongTy, LocalDate thoiGianLamViec) {
        this.soCMND = soCMND;
        this.ngayVaoCT = ngayVaoCT;
        this.maNganh = maNganh;
        this.tenCongViec = tenCongViec;
        this.tenCongTy = tenCongTy;
        this.diaChiCongTy = diaChiCongTy;
        this.thoiGianLamViec = thoiGianLamViec;
    }

    public SinhVien getSoCMND() {
        return soCMND;
    }

    public void setSoCMND(SinhVien soCMND) {
        this.soCMND = soCMND;
    }

    public LocalDate getNgayVaoCT() {
        return ngayVaoCT;
    }

    public void setNgayVaoCT(LocalDate ngayVaoCT) {
        this.ngayVaoCT = ngayVaoCT;
    }

    public Nganh getMaNganh() {
        return maNganh;
    }

    public void setMaNganh(Nganh maNganh) {
        this.maNganh = maNganh;
    }

    public String getTenCongViec() {
        return tenCongViec;
    }

    public void setTenCongViec(String tenCongViec) {
        this.tenCongViec = tenCongViec;
    }

    public String getTenCongTy() {
        return tenCongTy;
    }

    public void setTenCongTy(String tenCongTy) {
        this.tenCongTy = tenCongTy;
    }

    public String getDiaChiCongTy() {
        return diaChiCongTy;
    }

    public void setDiaChiCongTy(String diaChiCongTy) {
        this.diaChiCongTy = diaChiCongTy;
    }

    public LocalDate getThoiGianLamViec() {
        return thoiGianLamViec;
    }

    public void setThoiGianLamViec(LocalDate thoiGianLamViec) {
        this.thoiGianLamViec = thoiGianLamViec;
    }

    @Override
    public String toString() {
        return "CongViec{" +
                "soCMND=" + soCMND +
                ", ngayVaoCT=" + ngayVaoCT +
                ", maNganh=" + maNganh +
                ", tenCongViec='" + tenCongViec + '\'' +
                ", tenCongTy='" + tenCongTy + '\'' +
                ", diaChiCongTy='" + diaChiCongTy + '\'' +
                ", thoiGianLamViec=" + thoiGianLamViec +
                '}';
    }
}
