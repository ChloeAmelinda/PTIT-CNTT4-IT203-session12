package Session12.HW3.phan2;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/db_homework_session12";
        String user = "root";
        String pass = "123456";

        try (
                Connection conn = DriverManager.getConnection(url, user, pass);
                CallableStatement cs = conn.prepareCall("{CALL GET_SURGERY_FEE(?, ?)}")
        ) {

            cs.setInt(1, 1); // surgery_id

            cs.registerOutParameter(2, Types.DECIMAL);

            cs.execute();

            double totalCost = cs.getDouble(2);

            System.out.println("Chi phí phẫu thuật: " + totalCost);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}