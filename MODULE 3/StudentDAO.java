import java.sql.*;

public class StudentDAO {

    String url = "jdbc:mysql://localhost:3306/college";
    String user = "root";
    String pass = "root";

    // Get connection
    Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // INSERT method
    public void insertStudent(int id, String name, String grade) {

        try (Connection con = getConnection()) {

            String sql = "INSERT INTO students (id, name, grade) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, grade);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record inserted");

            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE method
    public void updateStudentGrade(int id, String newGrade) {

        try (Connection con = getConnection()) {

            String sql = "UPDATE students SET grade=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, newGrade);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record updated");

            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // INSERT
        dao.insertStudent(3, "Charlie", "C");

        // UPDATE
        dao.updateStudentGrade(2, "A+");
    }
}