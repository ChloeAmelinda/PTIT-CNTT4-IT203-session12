package Session12.HW4.phan2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/db_homework_session12";
        String user = "root";
        String pass = "123456";

        try (
                Connection conn = DriverManager.getConnection(url, user, pass);
                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO lab_results (patient_id, test_result, created_at) VALUES (?, ?, NOW())"
                )
        ) {

            // giả lập 1000 bản ghi
            for (int i = 1; i <= 1000; i++) {

                ps.setInt(1, i);
                ps.setDouble(2, Math.random() * 100);

                ps.executeUpdate(); // thực thi
            }

            System.out.println("Insert thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}