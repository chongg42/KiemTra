public class Main {
    public static void main(String[] args) throws Exception {
        QuanLyKhoHang kho1 = new QuanLyKhoHang();
        System.out.println("=== TEST equals ===");
        Product p1 = new Product(1, "Iphone 15", 25000000, 10);
        Product p2 = new Product(1, "iphone 14", 30000000, 5);
        Product p3 = new Product(2, "Iphone 13", 25000000, 10);
        Product p4 = new Product(3, "Iphone 12", 25000000, 10);
        Product p5 = new Product(4, "iphone 11", 30000000, 5);
        Product p6 = new Product(5, "Iphone 10", 25000000, 10);

        System.out.println(p1.equals(p2));
        System.out.println(p1.equals(p3));
        System.out.println(p1.equals(null));

        System.out.println("\n===  toString ===");
        System.out.println(p1);

        System.out.println("\n===  thêm sản phẩm ===");
        kho1.addProduct(0, p1);
        kho1.addProduct(0, p2);
        kho1.addProduct(1, p3);
        kho1.addProduct(2, p5);
        kho1.addProduct(3, p4);
        kho1.addProduct(4, p6);
        kho1.inKHo();
        kho1.delete(3);
        kho1.inKHo();
        kho1.sapXep();
        kho1.thongKe();
    }
}
