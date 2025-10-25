package iuh.fit.dao.impl;

import iuh.fit.dao.NhanVienDao;
import iuh.fit.model.NhanVien;
import iuh.fit.ultil.DatabaseCon;
import org.mariadb.jdbc.Connection;

import java.util.ArrayList;
import java.util.List;

public class NhanVienDaoImpl implements NhanVienDao {

    @Override
    public NhanVien getNhanVienById(int maNV) {
        return null;
    }

    @Override
    public List<NhanVien> getAll() {
        List<NhanVien> list = new ArrayList<NhanVien>();
        try(Connection con = DatabaseCon.getConnection()) {
            String sql = "SELECT * FROM NhanVien";
            var ps = con.prepareStatement(sql);
            var rs = ps.executeQuery();
            while (rs.next()) {
                NhanVien nv = new NhanVien();
                nv.setMaNV(rs.getInt("maNV"));
                nv.setTenNV(rs.getString("tenNV"));
                nv.setDiaChi(rs.getString("diaChi"));
                nv.setPhongBan(rs.getString("phongBan"));
                list.add(nv);
            }
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean addNhanVien(NhanVien nhanVien) {
        try(Connection con = DatabaseCon.getConnection()) {
            String sql = "INSERT INTO NhanVien(tenNV, diaChi, phongBan) VALUES(?, ?, ?)";
            var ps = con.prepareStatement(sql);
            ps.setString(1, nhanVien.getTenNV());
            ps.setString(2, nhanVien.getDiaChi());
            ps.setString(3, nhanVien.getPhongBan());
            int n = ps.executeUpdate();
            if (n > 0) {
                return true;
            }
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public boolean updateNhanVien(NhanVien nhanVien) {
        return false;
    }

    @Override
    public boolean deleteNhanVien(int maNV) {
        return false;
    }
}
