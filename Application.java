import java.sql.*;
import java.util.Scanner;

public class Application {
    public static void applyForCourse() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        System.out.print("Enter Course ID: ");
        int courseId = sc.nextInt();

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO Applications(student_id, course_id, status) VALUES (?, ?, 'PENDING')";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.executeUpdate();
            System.out.println("Application submitted.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
