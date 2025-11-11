import java.sql.*;
import java.util.Scanner;

public class FeedbackApp {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/feedback_db";
        String user = "root"; 
        String password = "Bhumika@2005";

        Scanner sc = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("\n Connected to Database Successfully!\n");

            while (true) {
                System.out.println("============== FEEDBACK SYSTEM ==============");
                System.out.println("1.  Add Feedback");
                System.out.println("2.  View Feedback");
                System.out.println("3.  Exit");
                System.out.println("=============================================");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                if (choice == 1) {
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter rating (1-5): ");
                    int rating = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter your comment: ");
                    String comment = sc.nextLine();

                    String query = "INSERT INTO feedback (name, rating, comment) VALUES (?, ?, ?)";
                    PreparedStatement pstmt = conn.prepareStatement(query);
                    pstmt.setString(1, name);
                    pstmt.setInt(2, rating);
                    pstmt.setString(3, comment);

                    pstmt.executeUpdate();
                    System.out.println("\n Feedback added successfully!\n");

                } else if (choice == 2) {
                    Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM feedback");

                    System.out.println("\n╔════╦══════════════════════════╦════════╦══════════════════════════════════════════╗");
                    System.out.printf("║ %-2s ║ %-24s ║ %-6s ║ %-40s ║\n", "ID", "Name", "Rate", "Comment");
                    System.out.println("╠════╬══════════════════════════╬════════╬══════════════════════════════════════════╣");

                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        int rating = rs.getInt("rating");
                        String comment = rs.getString("comment");

                        System.out.printf("║ %-2d ║ %-24s ║ %-6d ║ %-40s ║\n",
                                id, name, rating, comment.length() > 40 ? comment.substring(0, 37) + "..." : comment);
                    }

                    System.out.println("╚════╩══════════════════════════╩════════╩══════════════════════════════════════════╝\n");

                } else if (choice == 3) {
                    System.out.println("\n Thank you for using the Feedback System!");
                    break;

                } else {
                    System.out.println("\n Invalid choice! Please try again.\n");
                }
            }

            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
