package iuh.fit.servlet;

import iuh.fit.dao.NhanVienDao;
import iuh.fit.dao.impl.NhanVienDaoImpl;
import iuh.fit.model.NhanVien;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "them-nhan-vien", value = "/them-nv")
public class ThemNVServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        NhanVien nv = new NhanVien();
        nv.setTenNV(req.getParameter("tenNV"));
        nv.setDiaChi(req.getParameter("diaChi"));
        nv.setPhongBan(req.getParameter("phongBan"));
        NhanVienDao nhanVienDao = new NhanVienDaoImpl();
        boolean kq = nhanVienDao.addNhanVien(nv);
        if (kq) {
            resp.sendRedirect( req.getContextPath()+"/nhanviens");
        } else {
            resp.getWriter().println("Thêm nhân viên thất bại!");
        }
    }
}
