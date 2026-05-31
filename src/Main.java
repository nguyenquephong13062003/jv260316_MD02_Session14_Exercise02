import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Khởi tạo ArrayList để lưu trữ các số nguyên hợp lệ
        ArrayList<Integer> danhSachHopLe = new ArrayList<>();

        // Biến đếm số lượng chuỗi không hợp lệ
        int soChuoiKhongHopLe = 0;

        System.out.println("Nhập các chuỗi (cách nhau bởi khoảng trắng). Nhập 'exit' để kết thúc:");

        // Vòng lặp đọc dữ liệu liên tục cho đến khi người dùng nhập "exit"
        while (true) {
            // Đọc từng từ (chuỗi) được cách nhau bởi khoảng trắng hoặc dấu xuống dòng
            String input = scanner.next();

            // Điều kiện thoát vòng lặp (không phân biệt hoa thường)
            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                // Cố gắng ép kiểu chuỗi thành số nguyên
                int number = Integer.parseInt(input);

                // Nếu thành công, thêm số đó vào danh sách
                danhSachHopLe.add(number);

            } catch (NumberFormatException e) {
                // Nếu ép kiểu thất bại (chuỗi là chữ, số thực,...), bắt ngoại lệ và tăng biến đếm
                soChuoiKhongHopLe++;
            }
        }

        // --- Hiển thị kết quả thống kê ---
        System.out.println("\n--- KẾT QUẢ ---");
        System.out.println("Số chuỗi hợp lệ: " + danhSachHopLe.size());
        System.out.println("Số chuỗi không hợp lệ: " + soChuoiKhongHopLe);
        System.out.println("Danh sách số nguyên hợp lệ: " + danhSachHopLe);

        // Đóng scanner giải phóng tài nguyên
        scanner.close();
    }
}