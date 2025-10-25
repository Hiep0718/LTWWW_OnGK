package iuh.fit.dao;

import iuh.fit.model.NhanVien;

import java.util.List;

public interface NhanVienDao {
    public NhanVien getNhanVienById(int maNV);
    public List<NhanVien> getAll();
    public boolean addNhanVien(NhanVien nhanVien);
    public boolean updateNhanVien(NhanVien nhanVien);
    public boolean deleteNhanVien(int maNV);
}
