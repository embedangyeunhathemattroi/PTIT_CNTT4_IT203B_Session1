package B5;

public class Main {

    public static void main(String[] args) {

        User u = new User();

        try {
            u.setAge(-3); // thử nhập tuổi âm
            System.out.println("Tuổi: " + u.getAge());

        } catch (InvalidAgeException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }

        System.out.println("Chương trình vẫn tiếp tục chạy...");
    }
}