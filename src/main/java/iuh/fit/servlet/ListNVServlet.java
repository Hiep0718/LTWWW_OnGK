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
import java.util.List;

@WebServlet(name = "listNVServlet", value = "/nhanviens")
public class ListNVServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        NhanVienDao nhanVienDao = new NhanVienDaoImpl();
        List<NhanVien> listNV = nhanVienDao.getAll();
        req.setAttribute("dsNhanVien", listNV);
        req.getRequestDispatcher("nhan-vien.jsp").forward(req, resp);
    }
}
