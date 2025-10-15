import java.sql.*;
import java.util.Scanner;

public class StudentManagement {

    static final String URL = "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root"; // your MySQL username
    static final String PASSWORD = "12345"; // <-- change this

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice. Try again!");
            }
        }
    }

    public static void addStudent() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Course: ");
            String course = sc.nextLine();
            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            String sql = "INSERT INTO students(name, course, marks) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, course);
            pst.setInt(3, marks);

            int rows = pst.executeUpdate();
            System.out.println(rows + " student added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewAllStudents() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {

            ResultSet rs = st.executeQuery("SELECT * FROM students");
            System.out.println("\nID\tName\t\tCourse\t\tMarks");
            System.out.println("-------------------------------------------");

            while (rs.next()) {
                System.out.printf("%d\t%s\t\t%s\t\t%d\n",
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getInt("marks"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void searchStudent() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String sql = "SELECT * FROM students WHERE student_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                System.out.println("ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Marks: " + rs.getInt("marks"));
            } else {
                System.out.println("Student not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateStudent() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Student ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter new Name: ");
            String name = sc.nextLine();
            System.out.print("Enter new Course: ");
            String course = sc.nextLine();
            System.out.print("Enter new Marks: ");
            int marks = sc.nextInt();

            String sql = "UPDATE students SET name=?, course=?, marks=? WHERE student_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, course);
            pst.setInt(3, marks);
            pst.setInt(4, id);

            int rows = pst.executeUpdate();
            System.out.println(rows + " student record updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Student ID to delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM students WHERE student_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            int rows = pst.executeUpdate();
            System.out.println(rows + " student deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

