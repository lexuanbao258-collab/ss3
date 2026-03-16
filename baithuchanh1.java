package buoi3.baitap;

import java.util.Scanner;

public class baithuchanh1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập tên khách hàng: ");
        String tenKhachHang = sc.nextLine();

        System.out.print("Nhập tên sản phẩm: ");
        String tenSanPham = sc.nextLine();

        System.out.print("Nhập giá sản phẩm: ");
        double giaSanPham = sc.nextDouble();

        System.out.print("Nhập số lượng mua: ");
        int soLuong = sc.nextInt();

        System.out.print("Khách có thẻ thành viên không (true/false): ");
        boolean thanhVien = sc.nextBoolean();

        double thanhTien = giaSanPham * soLuong;
        double giamGia = 0;
        if (thanhVien) {
            giamGia = thanhTien * 0.10;
        }

        double tienVAT = (thanhTien - giamGia) * 0.08;
        double tongThanhToan = thanhTien - giamGia + tienVAT;

        System.out.println("\n===== THÔNG TIN HÓA ĐƠN =====");
        System.out.println("Khách hàng      : " + tenKhachHang);
        System.out.println("Sản phẩm        : " + tenSanPham);
        System.out.println("Số lượng        : " + soLuong);
        System.out.println("Đơn giá         : " + giaSanPham);
        System.out.println("Thành tiền      : " + thanhTien);
        System.out.println("Giảm giá        : " + giamGia);
        System.out.println("Tiền VAT        : " + tienVAT);
        System.out.println("Tổng thanh toán : " + tongThanhToan);

        sc.close();
    }
}
