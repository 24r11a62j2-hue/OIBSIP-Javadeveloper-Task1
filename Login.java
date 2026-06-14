import java.sql.*;
import java.util.Scanner;

public class Login {

    public static boolean login() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== LOGIN =====");

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Successful");
                return true;
            } else {
                System.out.println("Invalid Username or Password");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
