package iuh.fit.dao.impl;

import iuh.fit.dao.PhongBanDao;
import iuh.fit.model.PhongBan;
import iuh.fit.ultil.DatabaseCon;
import org.mariadb.jdbc.Connection;

import java.util.ArrayList;
import java.util.List;

public class PhongBanImpl implements PhongBanDao {

    @Override
    public boolean addPhongBan(PhongBan phongBan) {
        return false;
    }

    @Override
    public List<PhongBan> getAll() {
        List<PhongBan> phongBans = new ArrayList<PhongBan>();
        try(Connection con = DatabaseCon.getConnection()) {
            String sql = "select * from PhongBan";
            var ps = con.prepareStatement(sql);
            var rs = ps.executeQuery();
            while (rs.next()) {
                PhongBan pb = new PhongBan();
                pb.setMaPB(rs.getString("maPB"));
                pb.setTenPB(rs.getString("tenPB"));
                phongBans.add(pb);
            }
            return phongBans;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
