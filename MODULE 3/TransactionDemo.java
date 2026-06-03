import java.sql.*;

public class Transaction Demo {

    public static void main(String[] args) {

        try {

            Connection con =
                DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bankdb",
                    "root",
                    "root"
                );

            con.setAutoCommit(false);

            PreparedStatement debit =
                con.prepareStatement(
                    "UPDATE accounts SET balance=balance-? WHERE id=?"
                );

            PreparedStatement credit =
                con.prepareStatement(
                    "UPDATE accounts SET balance=balance+? WHERE id=?"
                );

            debit.setDouble(1,500);
            debit.setInt(2,1);

            credit.setDouble(1,500);
            credit.setInt(2,2);

            debit.executeUpdate();
            credit.executeUpdate();

            con.commit();

            System.out.println(
                "Transfer Successful"
            );

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}