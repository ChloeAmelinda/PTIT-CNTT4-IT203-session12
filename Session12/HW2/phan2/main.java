package Session12.HW2.phan2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class main {
    public static void main(String[] args) {
        try {
            String url = "jdbc:mysql://localhost:3306/db_homework_session12";
            String user = "root";
            String pass = "123456";

            Connection conn = DriverManager.getConnection(url, user, pass);

            double temperature = 37.5;
            int heartRate = 80;
            int patientId = 1;

            String sql = "UPDATE patients SET temperature = ?, heart_rate = ? WHERE patient_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDouble(1, temperature);
            ps.setInt(2, heartRate);
            ps.setInt(3, patientId);

            int rows = ps.executeUpdate();

            System.out.println("Số dòng cập nhật: " + rows);

            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
