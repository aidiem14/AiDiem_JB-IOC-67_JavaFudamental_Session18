package dao;
import db.DBUtility;
import model.entity.ProductEntity;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductDAO {

    public List<ProductEntity> getAllProducts() {
        List<ProductEntity> list = new ArrayList<>();
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM get_all_products()");
            rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(new ProductEntity(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"),
                        rs.getString("title"), rs.getDate("created").toLocalDate(), rs.getString("catalog"), rs.getInt("status")));
            }
        } catch (SQLException e) { e.printStackTrace(); } finally { DBUtility.closeAll(conn, stmt, rs); }
        return list;
    }

    // Kiểm tra tên trùng lặp (ngoại trừ ID hiện tại khi Cập nhật)
    public boolean isNameExist(String name, int excludeId) {
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("SELECT product_id FROM products WHERE product_name ILIKE ? AND product_id != ?");
            stmt.setString(1, name);
            stmt.setInt(2, excludeId);
            rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) { e.printStackTrace(); return false; } finally { DBUtility.closeAll(conn, stmt, rs); }
    }

    public void addProduct(ProductEntity p) {
        Connection conn = null; CallableStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareCall("{call add_product(?, ?, ?, ?, ?, ?)}");
            stmt.setString(1, p.getName()); stmt.setDouble(2, p.getPrice()); stmt.setString(3, p.getTitle());
            stmt.setDate(4, Date.valueOf(p.getCreated())); stmt.setString(5, p.getCatalog()); stmt.setInt(6, p.getStatus());
            stmt.execute();
        } catch (SQLException e) { e.printStackTrace(); } finally { DBUtility.closeAll(conn, stmt, null); }
    }

    public boolean updateProduct(ProductEntity p) {
        Connection conn = null; CallableStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareCall("{call update_product(?, ?, ?, ?, ?, ?, ?)}");
            stmt.setInt(1, p.getId()); stmt.setString(2, p.getName()); stmt.setDouble(3, p.getPrice());
            stmt.setString(4, p.getTitle()); stmt.setDate(5, Date.valueOf(p.getCreated()));
            stmt.setString(6, p.getCatalog()); stmt.setInt(7, p.getStatus());
            stmt.execute();
            return true;
        } catch (SQLException e) { return false; } finally { DBUtility.closeAll(conn, stmt, null); }
    }

    public boolean deleteProduct(int id) {
        Connection conn = null; CallableStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareCall("{call delete_product(?)}");
            stmt.setInt(1, id); stmt.execute();
            return true;
        } catch (SQLException e) { return false; } finally { DBUtility.closeAll(conn, stmt, null); }
    }

    public List<ProductEntity> searchByName(String name) {
        List<ProductEntity> list = new ArrayList<>();
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM search_product_by_name(?)");
            stmt.setString(1, name);
            rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(new ProductEntity(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"),
                        rs.getString("title"), rs.getDate("created").toLocalDate(), rs.getString("catalog"), rs.getInt("status")));
            }
        } catch (SQLException e) { e.printStackTrace(); } finally { DBUtility.closeAll(conn, stmt, rs); }
        return list;
    }

    public Map<String, Long> countByCatalog() {
        Map<String, Long> stats = new HashMap<>();
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM count_product_by_catalog()");
            rs = stmt.executeQuery();
            while (rs.next()) {
                stats.put(rs.getString("catalog_name"), rs.getLong("total"));
            }
        } catch (SQLException e) { e.printStackTrace(); } finally { DBUtility.closeAll(conn, stmt, rs); }
        return stats;
    }
}