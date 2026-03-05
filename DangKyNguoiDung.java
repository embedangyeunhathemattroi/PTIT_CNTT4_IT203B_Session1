import java.util.Scanner;

public class DangKyNguoiDung {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Nhập năm sinh của bạn: ");
            String input = sc.nextLine(); // nhập dạng chuỗi

            int namSinh = Integer.parseInt(input); // chuyển sang số nguyên

            int tuoi = 2026 - namSinh;
            System.out.println("Tuổi của bạn là: " + tuoi);

        } catch (NumberFormatException e) {
            // bắt lỗi khi nhập chữ thay vì số
            System.out.println("Lỗi: Bạn phải nhập năm sinh bằng số. ");

        } finally {
            // luôn thực hiện dù có lỗi hay không
            sc.close();
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
        }
    }
}