package dao;

import dto.SinhVienTotNghiepDTO;
import org.springframework.transaction.annotation.Transactional;
import model.Nganh;
import model.Truong;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class GraduationDAO {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Truong> getAllTruong() {
        String sql = "SELECT * FROM truong";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Truong.class));
    }
    public List<Nganh> getAllNganh() {
        String sql = "SELECT * FROM nganh";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Nganh.class));
    }
    @Transactional(rollbackFor = Exception.class)
    public void saveData(SinhVienTotNghiepDTO dto) {

        String sqlSV = "INSERT INTO sinh_vien (soCMND, hoTen, email, soDT, diaChi) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sqlSV,
                dto.getSoCMND(), dto.getHoTen(), dto.getEmail(), dto.getSdt(), dto.getDiaChi()
        );

        String sqlTN = "INSERT INTO tot_nghiep (soCMND,maTruong,maNganh,heTN,ngayTN,loaiTN) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sqlTN,
                dto.getSoCMND(),
                dto.getMaTruong(),
                dto.getMaNganh(),
                dto.getHeTN(),
                dto.getNgayTN(),
                dto.getLoaiTN()
        );
    }

    public List<model.SinhVien> timKiemSinhVien(String tuKhoa) {
        String sql = "SELECT * FROM sinh_vien WHERE hoTen LIKE ?";
        String keyword = "%" + tuKhoa + "%"; // Tìm kiếm gần đúng
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(model.SinhVien.class), keyword);
    }

    // --- YÊU CẦU 3.2: Tìm kiếm thông tin việc làm (JOIN 3 BẢNG) ---
    public List<dto.ThongTinViecLamDTO> timKiemViecLam(String tuKhoa) {
        String sql = "SELECT " +
                "   s.soCMND, " +
                "   s.hoTen, " +
                "   tn.maNganh AS maNganhTN, " +
                "   tn.maTruong, " +
                "   cv.maNganh AS maNganhCT, " +
                "   cv.tenCongTy, " +
                "   cv.thoiGianLamViec " +
                "FROM sinh_vien s " +
                "JOIN tot_nghiep tn ON s.soCMND = tn.soCMND " +
                "JOIN cong_viec cv ON s.soCMND = cv.soCMND " +
                "WHERE s.hoTen LIKE ?";

        String keyword = "%" + tuKhoa + "%";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(dto.ThongTinViecLamDTO.class), keyword);
    }
}
