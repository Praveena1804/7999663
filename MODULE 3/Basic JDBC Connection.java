import java.sql.*;

public class Basic JDBC Connection {

    public static void main(String[] args) {

        String url =
            "jdbc:mysql://localhost:3306/studentdb";

        String username = "root";
        String password = "1234";

        try {

            Connection con =
                DriverManager.getConnection(
                    url,
                    username,
                    password
                );

            Statement stmt =
                con.createStatement();

            ResultSet rs =
                stmt.executeQuery(
                    "SELECT * FROM students"
                );

            while(rs.next()) {

                System.out.println(
                    rs.getInt("id")
                    + " "
                    + rs.getString("name")
                );
            }

            con.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}