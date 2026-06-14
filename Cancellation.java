import java.sql.*;
import java.util.Scanner;

public class Cancellation {

    public static void cancelReservation() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter PNR Number: ");
            int pnr = sc.nextInt();

            String sql =
                    "DELETE FROM reservations WHERE pnr_no=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, pnr);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Reservation Cancelled");
            } else {
                System.out.println("PNR Not Found");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
