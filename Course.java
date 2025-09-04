import java.sql.*;
import java.util.Scanner;

public class Course {
    public static void addCourse() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Course Name: ");
        String name = sc.nextLine();
        System.out.print("Total Seats: ");
        int seats = sc.nextInt();
        System.out.print("Cut-off Marks: ");
        int cutoff = sc.nextInt();

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO Courses(course_name, total_seats, cutoff_marks) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, seats);
            ps.setInt(3, cutoff);
            ps.executeUpdate();
            System.out.println("Course added.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
