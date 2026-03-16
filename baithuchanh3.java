package buoi3.baitap;

import java.util.ArrayList;
import java.util.Scanner;

public class baithuchanh3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> dsLuong = new ArrayList<>();

        while (true) {
            System.out.println("\n===== MENU QUẢN LÝ LƯƠNG NHÂN VIÊN =====");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng số tiền thưởng cho nhân viên");
            System.out.println("4. Thoát chương trình");
            System.out.print("Chọn chức năng: ");

            int chon = sc.nextInt();

            switch (chon) {
                case 1:
                    System.out.println("\n--- NHẬP LƯƠNG NHÂN VIÊN ---");
                    while (true) {
                        System.out.print("Nhập lương nhân viên (-1 để kết thúc): ");
                        double luong = sc.nextDouble();

                        if (luong == -1) {
                            break;
                        }

                        if (luong < 0 || luong > 500000000) {
                            System.out.println("Lương không hợp lệ. Vui lòng nhập trong khoảng 0 đến 500 triệu.");
                            continue;
                        }

                        dsLuong.add(luong);

                        System.out.print("Phân loại: ");
                        if (luong < 5000000) {
                            System.out.println("Thu nhập thấp");
                        } else if (luong <= 15000000) {
                            System.out.println("Thu nhập trung bình");
                        } else if (luong <= 50000000) {
                            System.out.println("Thu nhập khá");
                        } else {
                            System.out.println("Thu nhập cao");
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- THỐNG KÊ ---");
                    if (dsLuong.isEmpty()) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        double tongLuong = 0;
                        double luongMax = dsLuong.get(0);
                        double luongMin = dsLuong.get(0);

                        for (double luong : dsLuong) {
                            tongLuong += luong;

                            if (luong > luongMax) {
                                luongMax = luong;
                            }

                            if (luong < luongMin) {
                                luongMin = luong;
                            }
                        }

                        double luongTrungBinh = tongLuong / dsLuong.size();

                        System.out.println("Số nhân viên đã nhập : " + dsLuong.size());
                        System.out.println("Lương trung bình     : " + luongTrungBinh);
                        System.out.println("Lương cao nhất       : " + luongMax);
                        System.out.println("Lương thấp nhất      : " + luongMin);
                        System.out.println("Tổng tiền lương      : " + tongLuong);
                    }
                    break;

                case 3:
                    System.out.println("\n--- TÍNH TỔNG TIỀN THƯỞNG ---");
                    if (dsLuong.isEmpty()) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        double tongThuong = 0;

                        for (double luong : dsLuong) {
                            double thuong;

                            if (luong < 5000000) {
                                thuong = luong * 0.05;
                            } else if (luong <= 15000000) {
                                thuong = luong * 0.10;
                            } else if (luong <= 50000000) {
                                thuong = luong * 0.15;
                            } else if (luong <= 100000000) {
                                thuong = luong * 0.20;
                            } else {
                                thuong = luong * 0.25;
                            }

                            tongThuong += thuong;
                        }

                        System.out.println("Tổng số tiền thưởng cho nhân viên: " + tongThuong);
                    }
                    break;

                case 4:
                    System.out.println("Kết thúc chương trình.");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        }
    }
}
