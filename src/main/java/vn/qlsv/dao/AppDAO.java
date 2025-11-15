package main.java.vn.qlsv.dao;

import main.java.vn.qlsv.model.KhaiBaoForm;
import main.java.vn.qlsv.model.ThongTinViecLamDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.List;

public class AppDAO {

    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Lưu thông tin khai báo:
     *  - Nếu SoCMND đã tồn tại trong SINHVIEN → báo lỗi (không cho lưu)
     *  - Thêm mới SINHVIEN, TOT_NGHIEP
     *  - Nếu có nhập thông tin việc làm → thêm CONG_VIEC
     */
    public void saveKhaiBao(KhaiBaoForm f) {

        // ===========================================
        // 0) KIỂM TRA CMND ĐÃ TỒN TẠI CHƯA?
        // ===========================================
        String sqlCheck = "SELECT COUNT(*) FROM SINHVIEN WHERE SoCMND = ?";
        Integer count = jdbcTemplate.queryForObject(sqlCheck, Integer.class, f.getSoCMND());

        if (count != null && count > 0) {
            // ném RuntimeException để Controller bắt và hiển thị lỗi
            throw new RuntimeException("Số CMND " + f.getSoCMND() + " đã tồn tại trong hệ thống!");
        }

        // ===========================================
        // 1) THÊM MỚI SINHVIEN
        // ===========================================
        String sqlSv =
                "INSERT INTO SINHVIEN(SoCMND, HoTen, Email, SoDT, DiaChi) " +
                        "VALUES(?,?,?,?,?)";

        jdbcTemplate.update(
                sqlSv,
                f.getSoCMND(),
                f.getHoTen(),
                f.getEmail(),
                f.getSoDT(),
                f.getDiaChi()
        );

        // ===========================================
        // 2) THÊM MỚI TOT_NGHIEP
        // ===========================================
        String sqlTn =
                "INSERT INTO TOT_NGHIEP(SoCMND, MaTruong, MaNganh, HeTN, NgayTN, LoaiTN) " +
                        "VALUES(?,?,?,?,?,?)";

        Date ngayTN = new Date(f.getNgayTN().getTime());

        jdbcTemplate.update(
                sqlTn,
                f.getSoCMND(),
                f.getMaTruong(),
                f.getMaNganh(),
                f.getHeTN(),
                ngayTN,
                f.getLoaiTN()
        );

        // ===========================================
        // 3) THÊM MỚI CONG_VIEC (nếu người dùng nhập)
        //    Ở đây mình dùng lại MaNganh tốt nghiệp (f.getMaNganh())
        //    cho cột MaNganh của CONG_VIEC để tránh lỗi FK.
        // ===========================================
        if (f.getTenCongTy() != null && !f.getTenCongTy().trim().isEmpty()) {

            String sqlCv =
                    "INSERT INTO CONG_VIEC(SoCMND, NgayVaoCongTy, MaNganh, TenCongTy, ThoiGianLamViec) " +
                            "VALUES(?,?,?,?,?)";

            // Dùng NgayTN làm NgayVaoCongTy cho đơn giản
            Date ngayVao = ngayTN;

            jdbcTemplate.update(
                    sqlCv,
                    f.getSoCMND(),          // SoCMND
                    ngayVao,                // NgayVaoCongTy
                    f.getMaNganh(),         // MaNganh (dùng chung với ngành tốt nghiệp -> chắc chắn tồn tại trong NGANH)
                    f.getTenCongTy(),       // TenCongTy
                    f.getThoiGianLamViec()  // ThoiGianLamViec
            );
        }
    }

    // ================================
    // TÌM KIẾM CƠ BẢN - FORM 1
    // ================================
    public List<KhaiBaoForm> searchSinhVien(String keyword) {
        String k = "%" + keyword + "%";
        String sql =
                "SELECT SoCMND, HoTen, Email, SoDT, DiaChi FROM SINHVIEN " +
                        "WHERE SoCMND LIKE ? OR HoTen LIKE ?";

        return jdbcTemplate.query(sql, new Object[]{k, k}, (rs, rowNum) -> {
            KhaiBaoForm form = new KhaiBaoForm();
            form.setSoCMND(rs.getString("SoCMND"));
            form.setHoTen(rs.getString("HoTen"));
            form.setEmail(rs.getString("Email"));
            form.setSoDT(rs.getString("SoDT"));
            form.setDiaChi(rs.getString("DiaChi"));
            return form;
        });
    }

    // ================================
    // TÌM KIẾM TỐT NGHIỆP + VIỆC LÀM - FORM 2
    // ================================
    public List<ThongTinViecLamDTO> searchViecLam(String keyword) {
        String k = "%" + keyword + "%";

        String sql =
                "SELECT s.SoCMND, s.HoTen, " +
                        "       tn.MaNganh AS MaNganhTN, tn.MaTruong, " +
                        "       cv.TenCongTy, cv.ThoiGianLamViec " +
                        "FROM SINHVIEN s " +
                        "JOIN TOT_NGHIEP tn ON s.SoCMND = tn.SoCMND " +
                        "LEFT JOIN CONG_VIEC cv ON s.SoCMND = cv.SoCMND " +
                        "WHERE s.SoCMND LIKE ? OR s.HoTen LIKE ?";

        return jdbcTemplate.query(sql, new Object[]{k, k}, new RowMapper<ThongTinViecLamDTO>() {
            @Override
            public ThongTinViecLamDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
                ThongTinViecLamDTO t = new ThongTinViecLamDTO();
                t.setSoCMND(rs.getString("SoCMND"));
                t.setHoTen(rs.getString("HoTen"));
                t.setMaNganhTotNghiep(rs.getString("MaNganhTN"));      // ngành tốt nghiệp
                t.setMaTruong(rs.getString("MaTruong"));
                // ngành trong CONG_VIEC (đang dùng chung với MaNganh tốt nghiệp)
                t.setTenCongTy(rs.getString("TenCongTy"));
                t.setThoiGianLamViec(rs.getString("ThoiGianLamViec"));
                return t;
            }
        });
    }
}
