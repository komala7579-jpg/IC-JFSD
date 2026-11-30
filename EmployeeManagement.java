
import java.sql.*;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String pass = "Komala@2126";

        return DriverManager.getConnection(url, user, pass);
    }
}

public class EmployeeManagement {
    static Scanner sc = new Scanner(System.in);

    static void insert(Connection con) throws Exception {
        String sql = "INSERT INTO employees VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter ID: ");
        ps.setInt(1, sc.nextInt());

        System.out.print("Enter Name: ");
        ps.setString(2, sc.next());

        System.out.print("Enter Designation: ");
        ps.setString(3, sc.next());

        System.out.print("Enter Department: ");
        ps.setString(4, sc.next());

        System.out.print("Enter Salary: ");
        ps.setDouble(5, sc.nextDouble());

        ps.executeUpdate();
        System.out.println("Employee inserted successfully");
    }

    static void display(Connection con) throws Exception {
        String sql = "SELECT * FROM employees";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("employee_id"));
            System.out.println("Name: " + rs.getString("employee_name"));
            System.out.println("Designation: " + rs.getString("designation"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Salary: " + rs.getDouble("salary"));
            System.out.println("----------------------");
        }
    }

    static void update(Connection con) throws Exception {
        String sql = "UPDATE employees SET salary=? WHERE employee_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Salary: ");
        double salary = sc.nextDouble();

        ps.setDouble(1, salary);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Salary updated successfully");
        else
            System.out.println("Employee ID not found");
    }

    static void delete(Connection con) throws Exception {
        String sql = "DELETE FROM employees WHERE employee_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Employee deleted successfully");
        else
            System.out.println("Employee ID not found");
    }

    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();
            System.out.println("Database Connected Successfully");

            int choice;

            do {
                System.out.println("\n1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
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
