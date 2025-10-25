package iuh.fit.dao;

import iuh.fit.model.PhongBan;

import java.util.List;

public interface PhongBanDao {
    public boolean addPhongBan(PhongBan phongBan);
    public List<PhongBan> getAll();

}
