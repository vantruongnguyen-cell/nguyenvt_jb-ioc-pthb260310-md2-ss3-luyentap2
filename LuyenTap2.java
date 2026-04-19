package BaiTapVeNha_Session3;

import java.util.Scanner;

public class LuyenTap2 {
    static void main() {

        int count = 0;
        double sum = 0;
        double max = Double.MIN_VALUE;
        double min = Double.MAX_VALUE;
        while(true){
            System.out.println("*************** MENU NHẬP ĐIỂM ********************");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.println("Lựa chọn của bạn: ");
            Scanner sc = new Scanner(System.in);

            int choice = sc.nextInt();
            switch (choice){
                case 1:
                while(true){
                    System.out.println("--- Nhập điểm học viên (nhập -1 để dừng) --- ");
                    System.out.println("Nhập điểm: ");
                    double diem = sc.nextDouble();

                    if(diem == -1) break;

                    if(diem < 0 || diem >10){
                        System.out.println("Điểm không hợp lệ. Nhập lại !!");
                        continue;
                    }

                    if (diem < 5) {
                        System.out.println("Xếp loại: Yếu");
                    } else if (diem < 7) {
                        System.out.println("Xếp loại: Trung Bình");
                    } else if (diem < 8) {
                        System.out.println("Xếp loại: Khá");
                    } else if (diem < 9) {
                        System.out.println("Xếp loại: Giỏi");
                    } else {
                        System.out.println("Xếp loại: Xuất sắc");
                    }

                    // Cập nhật thống kê
                    count ++;
                    sum += diem;
                    if(diem > max) max = diem;
                    if(diem < min) min = diem;
                }
                break;
                case 2:
                    if(count == 0)
                        System.out.println("Không có dữ liệu");
                    else{
                        System.out.println("--- Kết quả ---");
                        System.out.println("Số học viên đã nhập: " + count);
                        System.out.println("Điểm trung bình: "+(sum/count));
                        System.out.println("Điểm cao nhất: "+max);
                        System.out.println("Điểm thấp nhất: "+min);
                    }
                    break;
                case 3:
                    System.out.println("Kết thúc chương trình");
                    System.exit(0);
            }
        }


    }
}
