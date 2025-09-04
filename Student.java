import java.sql.*;
import java.util.Scanner;

public class Student {
    public static void registerStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter DOB (YYYY-MM-DD): ");
        String dob = sc.nextLine();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO Students(name, email, dob, marks) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setDate(3, Date.valueOf(dob));
            ps.setInt(4, marks);
            ps.executeUpdate();
            System.out.println("Student registered successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
