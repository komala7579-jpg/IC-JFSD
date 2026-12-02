 
    
import java.sql.*;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String pass = "Komala@2126";
        return DriverManager.getConnection(url, user, pass);
    }
}

public class StudentManagement {
    static Scanner sc = new Scanner(System.in);

    static void insert(Connection con) throws Exception {
        String sql = "INSERT INTO students VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter ID: ");
        ps.setInt(1, sc.nextInt());

        System.out.print("Enter Name: ");
        ps.setString(2, sc.next());

        System.out.print("Enter Age: ");
        ps.setInt(3, sc.nextInt());

        System.out.print("Enter Department: ");
        ps.setString(4, sc.next());

        System.out.print("Enter Marks: ");
        ps.setDouble(5, sc.nextDouble());

        ps.executeUpdate();
        System.out.println("Student inserted successfully");
    }

    static void display(Connection con) throws Exception {
        String sql = "SELECT * FROM students";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("student_id"));
            System.out.println("Name: " + rs.getString("student_name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Marks: " + rs.getDouble("marks"));
            System.out.println("----------------------");
        }
    }

    static void update(Connection con) throws Exception {
        String sql = "UPDATE students SET marks=? WHERE student_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Marks: ");
        double marks = sc.nextDouble();

        ps.setDouble(1, marks);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Marks updated successfully");
        else
            System.out.println("Student ID not found");
    }

    static void delete(Connection con) throws Exception {
        String sql = "DELETE FROM students WHERE student_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Student deleted successfully");
        else
            System.out.println("Student ID not found");
    }

    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();
            System.out.println("Database Connected Successfully");

            int choice;

            do {
                System.out.println("\n1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        insert(con);
                        break;

                    case 2:
                        display(con);
                        break;

                    case 3:
                        update(con);
                        break;

                    case 4:
                        delete(con);
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 5);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

