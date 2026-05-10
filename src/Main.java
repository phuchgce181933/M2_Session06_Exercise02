import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static String fullName = "";
    static String email = "";
    static String phone = "";
    static String password = "";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n*********** QUẢN LÝ NGƯỜI DÙNG ***************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");

            System.out.print("Lựa chọn của bạn: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    // Nhập thông tin
                    System.out.print("Nhập họ tên: ");
                    fullName = scanner.nextLine();

                    System.out.print("Nhập email: ");
                    email = scanner.nextLine();

                    System.out.print("Nhập số điện thoại: ");
                    phone = scanner.nextLine();

                    System.out.print("Nhập mật khẩu: ");
                    password = scanner.nextLine();

                    System.out.println("Nhập thông tin thành công!");
                    break;

                case 2:
                    // Chuẩn hóa họ tên
                    if (fullName.isEmpty()) {
                        System.out.println("Chưa có dữ liệu!");
                    } else {

                        fullName = normalizeName(fullName);

                        System.out.println("Họ tên sau chuẩn hóa: " + fullName);
                    }
                    break;

                case 3:
                    // Kiểm tra email
                    if (email.isEmpty()) {
                        System.out.println("Chưa có email!");
                    } else {

                        if (isValidEmail(email)) {
                            System.out.println("Email hợp lệ");
                        } else {
                            System.out.println("Email không hợp lệ");
                        }
                    }
                    break;

                case 4:
                    // Kiểm tra số điện thoại
                    if (phone.isEmpty()) {
                        System.out.println("Chưa có số điện thoại!");
                    } else {

                        if (isValidPhone(phone)) {
                            System.out.println("Số điện thoại hợp lệ");
                        } else {
                            System.out.println("Số điện thoại không hợp lệ");
                        }
                    }
                    break;

                case 5:
                    // Kiểm tra mật khẩu
                    if (password.isEmpty()) {
                        System.out.println("Chưa có mật khẩu!");
                    } else {

                        if (isValidPassword(password)) {
                            System.out.println("Mật khẩu hợp lệ");
                        } else {
                            System.out.println("Mật khẩu không hợp lệ");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);

        scanner.close();
    }

    // =========================
    // Chuẩn hóa họ tên
    // =========================
    public static String normalizeName(String name) {

        name = name.trim().toLowerCase();

        String[] words = name.split("\\s+");

        StringBuilder result = new StringBuilder();

        for (String word : words) {

            result.append(Character.toUpperCase(word.charAt(0)))
                    .append(word.substring(1))
                    .append(" ");
        }

        return result.toString().trim();
    }

    // =========================
    // Validate Email
    // =========================
    public static boolean isValidEmail(String email) {

        String regex = "^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,6}$";

        return email.matches(regex);
    }

    // =========================
    // Validate Phone VN
    // =========================
    public static boolean isValidPhone(String phone) {

        String regex = "^(03|05|07|08|09)\\d{8}$";

        return phone.matches(regex);
    }

    // =========================
    // Validate Password
    // =========================
    public static boolean isValidPassword(String password) {

        String regex =
                "^(?=.*[a-z])" +
                        "(?=.*[A-Z])" +
                        "(?=.*\\d)" +
                        "(?=.*[@#$!%])" +
                        ".{8,}$";

        return password.matches(regex);
    }
}