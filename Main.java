import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- College Admission System ---");
            System.out.println("1. Register Student");
            System.out.println("2. Add Course");
            System.out.println("3. Apply for Course");
            System.out.println("4. Process Applications");
            System.out.println("5. Export Admission List (CSV)");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> Student.registerStudent();
                case 2 -> Course.addCourse();
                case 3 -> Application.applyForCourse();
                case 4 -> AdminPanel.processApplications();
                case 5 -> ExportService.exportToCSV("admission_list.csv");
                case 6 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
