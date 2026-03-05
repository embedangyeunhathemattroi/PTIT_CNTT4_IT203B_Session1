package B6;

import java.util.Scanner;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        User user = new User();

        try {
            System.out.print("Nhập tên người dùng: ");
            String name = sc.nextLine();
            user.setName(name);

            System.out.print("Nhập năm sinh: ");
            String input = sc.nextLine();

            int year = Integer.parseInt(input);
            int age = 2026 - year;

            user.setAge(age);

            user.printName();
            System.out.println("Tuổi: " + user.getAge());

            System.out.print("Nhập tổng số người: ");
            int total = sc.nextInt();

            System.out.print("Nhập số nhóm: ");
            int groups = sc.nextInt();

            if (groups == 0) {
                System.out.println("Không thể chia cho 0!");
            } else {
                int result = total / groups;
                System.out.println("Mỗi nhóm có: " + result + " người");
            }
            FileService.saveToFile();

        } catch (NumberFormatException e) {
            Logger.logError("Lỗi nhập số: " + e.getMessage());
        } catch (InvalidAgeException e) {
            Logger.logError("Lỗi tuổi người dùng: " + e.getMessage());
        } catch (IOException e) {
            Logger.logError("Lỗi ghi file: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
        }

        System.out.println("Chương trình kết thúc an toàn.");
    }
}