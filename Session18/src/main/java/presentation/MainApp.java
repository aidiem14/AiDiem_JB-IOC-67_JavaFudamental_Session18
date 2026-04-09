package presentation;

import business.ProductManager;
import model.dto.ProductDTO;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MainApp {
    private static Scanner sc = new Scanner(System.in);
    private static ProductManager manager = new ProductManager();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n***************** PRODUCT MANAGEMENT *****************");
            System.out.println("1. Danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Thống kê số lượng sản phẩm theo danh mục");
            System.out.println("8. Thoát");
            System.out.print("Vui lòng chọn: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": displayList(manager.getAllProducts()); break;
                case "2": addProduct(); break;
                case "3": updateProduct(); break;
                case "4": deleteProduct(); break;
                case "5": searchProduct(); break;
                case "6": displayList(manager.getProductsSortedByPriceAsc()); break;
                case "7": statistics(); break;
                case "8": System.out.println("Tạm biệt!"); return;
                default: System.out.println("Lựa chọn sai!");
            }
        }
    }

    // --- Các hàm tiện ích Validation ---
    private static String inputString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Dữ liệu không được để trống!");
        }
    }

    private static double inputDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Vui lòng nhập số hợp lệ!"); }
        }
    }

    private static LocalDate inputDate(String prompt) {
        while (true) {
            System.out.print(prompt + " (yyyy-MM-dd): ");
            try { return LocalDate.parse(sc.nextLine().trim()); }
            catch (DateTimeParseException e) { System.out.println("Sai định dạng ngày! Vui lòng nhập yyyy-MM-dd."); }
        }
    }

    private static int inputStatus() {
        while (true) {
            System.out.print("Nhập trạng thái (1: Hoạt động, 0: Ngừng bán): ");
            String st = sc.nextLine().trim();
            if (st.equals("1") || st.equals("0")) return Integer.parseInt(st);
            System.out.println("Vui lòng chỉ nhập 1 hoặc 0!");
        }
    }

    // --- Xử lý chức năng ---
    private static void displayList(List<ProductDTO> list) {
        System.out.println("\n--- DANH SÁCH SẢN PHẨM ---");
        if (list.isEmpty()) System.out.println("Trống.");
        else list.forEach(System.out::println);
    }

    private static void addProduct() {
        System.out.println("\n--- THÊM MỚI SẢN PHẨM ---");
        String name = inputString("Tên sản phẩm: ");
        double price = inputDouble("Giá sản phẩm: ");
        String title = inputString("Tiêu đề: ");
        LocalDate date = inputDate("Ngày tạo");
        String catalog = inputString("Danh mục: ");
        int status = inputStatus();
        System.out.println(manager.addProduct(name, price, title, date, catalog, status));
    }

    private static void updateProduct() {
        System.out.println("\n--- CẬP NHẬT SẢN PHẨM ---");
        int id = (int) inputDouble("Nhập ID sản phẩm cần cập nhật: ");
        String name = inputString("Tên mới: ");
        double price = inputDouble("Giá mới: ");
        String title = inputString("Tiêu đề mới: ");
        LocalDate date = inputDate("Ngày tạo mới");
        String catalog = inputString("Danh mục mới: ");
        int status = inputStatus();
        System.out.println(manager.updateProduct(id, name, price, title, date, catalog, status));
    }

    private static void deleteProduct() {
        int id = (int) inputDouble("\nNhập ID sản phẩm cần xóa: ");
        System.out.println(manager.deleteProduct(id));
    }

    private static void searchProduct() {
        String name = inputString("\nNhập tên sản phẩm cần tìm: ");
        displayList(manager.searchByName(name));
    }

    private static void statistics() {
        System.out.println("\n--- THỐNG KÊ THEO DANH MỤC ---");
        Map<String, Long> stats = manager.getStatistics();
        if (stats.isEmpty()) System.out.println("Chưa có dữ liệu.");
        else stats.forEach((cat, total) -> System.out.println("Danh mục: " + cat + " | Số lượng: " + total));
    }
}