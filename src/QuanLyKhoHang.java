public class QuanLyKhoHang {
    private Product[][] khoHang = new Product[5][20];
    private int[] counts = new int[5];

    public void addProduct(int categoryId, Product p) {
        if (counts[categoryId] >= 20) {
            System.out.println("Danh mục đã đầy, không thể thêm sản phẩm");
            return;
        }

        for (int i = 0; i < counts[categoryId]; i++) 
            if (khoHang[categoryId][i].equals(p)||khoHang[categoryId][i].getId()==(p.getId())) {
                System.out.println("Thêm không thành công");
                return;
            }
        

        khoHang[categoryId][counts[categoryId]++] = p;

        StringBuilder sb = new StringBuilder();
        sb.append("Đã thêm sản phẩm ")
                .append(p.getName())
                .append(" vào danh mục ")
                .append(categoryId);
        System.out.println(sb);
    }

    public void search(String keyword) {
        boolean found = false;

        for (int c = 0; c < 5; c++) 
            for (int i = 0; i < counts[c]; i++) 
                if (khoHang[c][i].getName().toLowerCase().contains(keyword.toLowerCase())) {
                    System.out.println(khoHang[c][i]);
                    found = true;
                }
            
        

        if (!found) {
            System.out.println("Không tìm thấy sản phẩm phù hợp");
        }
    }

    public void delete(int id) {
        for (int c = 0; c < 5; c++) {
            for (int i = 0; i < counts[c]; i++) {
                if (khoHang[c][i].getId() == id) {

                    // dịch mảng
                    for (int j = i; j < counts[c] - 1; j++) {
                        khoHang[c][j] = khoHang[c][j + 1];
                    }
                    khoHang[c][--counts[c]] = null;

                    System.out.println("Đã xóa sản phẩm id = " + id);
                    return;
                }
            }
        }
        System.out.println("Không tìm thấy sản phẩm cần xóa");
    }

    public void inKHo() {
        System.out.println("\n=== IN KHO ===");
        for (int c = 0; c < 5; c++) {
            System.out.println("Danh mục " + c + ":");
            for (int i = 0; i < counts[c]; i++) {
                System.out.println("  " + khoHang[c][i]);
            }
        }
    }

    public void sapXep() {
        int n = 0; // số sản phảm trng kho
        for (int i : counts)
            n += i;

        Product[] arr = new Product[n];
        int idx = 0;
        for (int c = 0; c < 5; c++)
            for (int i = 0; i < counts[c]; i++)
                arr[idx++] = khoHang[c][i];
        for (int i = 0; i < n; i++)
            for (int j = i; j < n; j++) {
                if (arr[i].getPrice() > arr[j].getPrice()) {
                    Product temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
            System.out.println("kho hàng sau khi được sắp xếp");
            for (Product product : arr) {
                System.out.println(product);
            }
    }

    public void thongKe() {
        double max = 0;
        int danhMuc = 0;

        System.out.println("Danh mục | Tổng giá trị");

        for (int c = 0; c < 5; c++) {
            double sum = 0;
            for (int i = 0; i < counts[c]; i++) {
                sum += khoHang[c][i].getPrice()
                        * khoHang[c][i].getQuantity();
            }
            System.out.println(c + "        | " + sum);

            if (sum > max) {
                max = sum;
                danhMuc = c;
            }
        }
        System.out.println("Danh mục có giá trị lớn nhất: " + danhMuc);
    }

}
