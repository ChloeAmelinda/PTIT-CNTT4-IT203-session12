package Session12.HW1.phan2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class main {
    public static void main(String[] args) {
        try {
            // 1. Kết nối DB
            String url = "jdbc:mysql://localhost:3306/db_homework_session12";            String user = "root";
            String passDB = "123456";

            Connection conn = DriverManager.getConnection(url, user, passDB);

            // 2. Input giả lập
            String code = "D001";
            String pass = "123";

            // 3. SQL
            String sql = "SELECT * FROM doctors WHERE doctor_code = ? AND password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            // 4. Gán tham số
            ps.setString(1, code);
            ps.setString(2, pass);

            // 5. Execute
            ResultSet rs = ps.executeQuery();

            // 6. Check login
            if (rs.next()) {
                System.out.println("Đăng nhập thành công");
            } else {
                System.out.println("Sai tài khoản hoặc mật khẩu");
            }

            // 7. Đóng kết nối
            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}