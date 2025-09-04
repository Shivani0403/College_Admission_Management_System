import java.io.FileWriter;
import java.sql.*;

public class ExportService {
    public static void exportToCSV(String filePath) {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT s.name, s.email, c.course_name, a.status " +
                     "FROM Applications a " +
                     "JOIN Students s ON a.student_id = s.student_id " +
                     "JOIN Courses c ON a.course_id = c.course_id " +
                     "WHERE a.status = 'APPROVED'");
             FileWriter writer = new FileWriter(filePath)) {

            writer.write("Name,Email,Course,Status\n");

            while (rs.next()) {
                writer.write(rs.getString("name") + "," +
                             rs.getString("email") + "," +
                             rs.getString("course_name") + "," +
                             rs.getString("status") + "\n");
            }

            System.out.println("CSV exported to " + filePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
