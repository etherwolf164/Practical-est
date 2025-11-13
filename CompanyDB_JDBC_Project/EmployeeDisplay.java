import java.sql.*;

public class EmployeeDisplay {
    public static void main(String[] args) {
        // JDBC URL, username, and password of MySQL server
        String url = "jdbc:mysql://localhost:3306/CompanyDB";
        String user = "root";  
        String password = "1234";  

        // SQL query
        String query = "SELECT employee_id, name, salary FROM Employee";

        try {
            // Load and register the JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection using DriverManager
            Connection con = DriverManager.getConnection(url, user, password);

            // Create statement object
            Statement stmt = con.createStatement();

            // Execute query
            ResultSet rs = stmt.executeQuery(query);

            // Display results in a tabular format
            System.out.println("--------------------------------------------------");
            System.out.printf("%-15s %-20s %-10s\n", "Employee ID", "Name", "Salary");
            System.out.println("--------------------------------------------------");

            while (rs.next()) {
                int id = rs.getInt("employee_id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");

                System.out.printf("%-15d %-20s %-10.2f\n", id, name, salary);
            }

            System.out.println("--------------------------------------------------");

            // Close connections
            rs.close();
            stmt.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found. Please add the driver to your classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error occurred!");
            e.printStackTrace();
        }
    }
}
