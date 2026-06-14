import java.sql.*;
import java.util.Scanner;

public class Reservation {

    public static void addReservation() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("PNR Number: ");
            int pnr = sc.nextInt();
            sc.nextLine();

            System.out.print("Train Number: ");
            String trainNo = sc.nextLine();

            System.out.print("Train Name: ");
            String trainName = sc.nextLine();

            System.out.print("Class Type: ");
            String classType = sc.nextLine();

            System.out.print("Journey Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            System.out.print("Source: ");
            String source = sc.nextLine();

            System.out.print("Destination: ");
            String destination = sc.nextLine();

            String sql =
                    "INSERT INTO reservations VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, pnr);
            ps.setString(2, trainNo);
            ps.setString(3, trainName);
            ps.setString(4, classType);
            ps.setString(5, date);
            ps.setString(6, source);
            ps.setString(7, destination);

            ps.executeUpdate();

            System.out.println("Reservation Added Successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewReservations() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM reservations");

            System.out.println("\n===== RESERVATIONS =====");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("pnr_no")
                                + " | "
                                + rs.getString("train_no")
                                + " | "
                                + rs.getString("train_name")
                                + " | "
                                + rs.getString("source")
                                + " -> "
                                + rs.getString("destination"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
