package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBReadTest {

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "7019635329"
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT username, password FROM login_data"
            );

            while (rs.next()) {
                String username = rs.getString("username");
                String password = rs.getString("password");

                System.out.println(username + " | " + password);
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
