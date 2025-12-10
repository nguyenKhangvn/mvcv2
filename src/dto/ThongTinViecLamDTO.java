package dto;

public class ThongTinViecLamDTO {
    private String soCMND;
    private String hoTen;

    // Thông tin tốt nghiệp
    private String maNganhTN; // MaNganh ở bảng TOT_NGHIEP
    private String maTruong;

    // Thông tin việc làm
    private String maNganhCT; // MaNganh ở bảng CONG_VIEC
    private String tenCongTy;
    private String thoiGianLamViec;

    public String getSoCMND() {
        return soCMND;
    }

    public void setSoCMND(String soCMND) {
        this.soCMND = soCMND;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getMaNganhTN() {
        return maNganhTN;
    }

    public void setMaNganhTN(String maNganhTN) {
        this.maNganhTN = maNganhTN;
    }

    public String getMaTruong() {
        return maTruong;
    }

    public void setMaTruong(String maTruong) {
        this.maTruong = maTruong;
    }

    public String getMaNganhCT() {
        return maNganhCT;
    }

    public void setMaNganhCT(String maNganhCT) {
        this.maNganhCT = maNganhCT;
    }

    public String getTenCongTy() {
        return tenCongTy;
    }

    public void setTenCongTy(String tenCongTy) {
        this.tenCongTy = tenCongTy;
    }

    public String getThoiGianLamViec() {
        return thoiGianLamViec;
    }

    public void setThoiGianLamViec(String thoiGianLamViec) {
        this.thoiGianLamViec = thoiGianLamViec;
    }
}
