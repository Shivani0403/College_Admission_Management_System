import java.sql.*;

public class AdminPanel {
    public static void processApplications() {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT a.application_id, s.marks, c.cutoff_marks " +
                           "FROM Applications a " +
                           "JOIN Students s ON a.student_id = s.student_id " +
                           "JOIN Courses c ON a.course_id = c.course_id " +
                           "WHERE a.status = 'PENDING'";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                int appId = rs.getInt("application_id");
                int marks = rs.getInt("marks");
                int cutoff = rs.getInt("cutoff_marks");
                String status = (marks >= cutoff) ? "APPROVED" : "REJECTED";

                String update = "UPDATE Applications SET status = ?, merit_score = ? WHERE application_id = ?";
                PreparedStatement ps = conn.prepareStatement(update);
                ps.setString(1, status);
                ps.setInt(2, marks); // marks as merit score
                ps.setInt(3, appId);
                ps.executeUpdate();
            }
            System.out.println("Applications processed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
