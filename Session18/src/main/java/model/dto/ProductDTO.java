package model.dto;
import java.time.LocalDate;

public class ProductDTO {
    private int id;
    private String name;
    private double price;
    private String title;
    private LocalDate created;
    private String catalog;
    private String statusText;

    public ProductDTO(int id, String name, double price, String title, LocalDate created, String catalog, int status) {
        this.id = id; this.name = name; this.price = price; this.title = title;
        this.created = created; this.catalog = catalog;
        this.statusText = (status == 1) ? "Đang bán" : "Ngừng bán";
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("ID: %-3d | Tên: %-20s | Giá: %10.2f | Danh mục: %-15s | Ngày: %s | Trạng thái: %s",
                id, name, price, catalog, created, statusText);
    }
}