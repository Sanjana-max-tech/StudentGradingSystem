import java.sql.*;
import java.util.Scanner;

public class StudentGradingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";       
        String password = "Sanjana@16"; 

        String[] subjects = {"English", "Maths", "Biology", "Chemistry", "Physics"};

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            String query = "SELECT * FROM students WHERE roll_no = ? AND student_name = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, roll);
            pst.setString(2, name);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                int[] marks = {
                    rs.getInt("english"),
                    rs.getInt("maths"),
                    rs.getInt("biology"),
                    rs.getInt("chemistry"),
                    rs.getInt("physics")
                };

                double total = 0;
                for (int m : marks) total += m;
                double avg = total / 5;

                String grade;
                if (avg >= 90) grade = "A+";
                else if (avg >= 80) grade = "A";
                else if (avg >= 70) grade = "B";
                else if (avg >= 60) grade = "C";
                else grade = "D";

                String remark = (avg >= 40) ? "PASS" : "FAIL";

                
                System.out.println("\n==============================================");
                System.out.println("          SNM SENIOR SECONDARY SCHOOL");
                System.out.println("==============================================");
                System.out.printf("Roll No      : %d%n", roll);
                System.out.printf("Student Name : %s%n", name);
                System.out.println("----------------------------------------------");
                System.out.println("S.No | Subject Name | Marks | Total");
                System.out.println("----------------------------------------------");
                for (int i = 0; i < 5; i++) {
                    System.out.printf("%-4d | %-12s | %-5d | 100%n", (i + 1), subjects[i], marks[i]);
                }
                System.out.println("----------------------------------------------");
                System.out.printf("Average: %.2f   Grade: %s%n", avg, grade);
                System.out.println("Remark : " + remark);
                System.out.println("==============================================");

            } else {
                System.out.println("Student not found in the database.");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
