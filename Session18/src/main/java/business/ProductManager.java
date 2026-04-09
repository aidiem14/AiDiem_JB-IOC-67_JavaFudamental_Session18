package business;
import dao.ProductDAO;
import model.dto.ProductDTO;
import model.entity.ProductEntity;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductManager {
    private ProductDAO dao = new ProductDAO();

    // Hàm tiện ích chuyển Entity sang DTO
    private ProductDTO mapToDTO(ProductEntity e) {
        return new ProductDTO(e.getId(), e.getName(), e.getPrice(), e.getTitle(), e.getCreated(), e.getCatalog(), e.getStatus());
    }

    public List<ProductDTO> getAllProducts() {
        return dao.getAllProducts().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public String addProduct(String name, double price, String title, LocalDate created, String catalog, int status) {
        if (dao.isNameExist(name, 0)) return "Lỗi: Tên sản phẩm đã tồn tại!";
        if (price <= 0) return "Lỗi: Giá sản phẩm phải lớn hơn 0!";
        dao.addProduct(new ProductEntity(0, name, price, title, created, catalog, status));
        return "Thêm sản phẩm thành công!";
    }

    public String updateProduct(int id, String name, double price, String title, LocalDate created, String catalog, int status) {
        if (dao.isNameExist(name, id)) return "Lỗi: Tên sản phẩm đã bị trùng với sản phẩm khác!";
        if (price <= 0) return "Lỗi: Giá sản phẩm phải lớn hơn 0!";

        boolean success = dao.updateProduct(new ProductEntity(id, name, price, title, created, catalog, status));
        return success ? "Cập nhật thành công!" : "Cập nhật thất bại (Không tìm thấy ID)!";
    }

    public String deleteProduct(int id) {
        boolean success = dao.deleteProduct(id);
        return success ? "Đã xóa sản phẩm!" : "Lỗi: Xóa thất bại!";
    }

    public List<ProductDTO> searchByName(String keyword) {
        return dao.searchByName(keyword).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // Yêu cầu 6: Sắp xếp theo giá tăng dần (Áp dụng Stream API)
    public List<ProductDTO> getProductsSortedByPriceAsc() {
        return dao.getAllProducts().stream()
                .map(this::mapToDTO)
                .sorted(Comparator.comparingDouble(ProductDTO::getPrice))
                .collect(Collectors.toList());
    }

    public Map<String, Long> getStatistics() {
        return dao.countByCatalog();
    }
}