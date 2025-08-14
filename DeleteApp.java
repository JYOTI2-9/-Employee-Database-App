package jdbc_app;


import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
public class DeleteApp {
	public static void main(String[] args) {
        try (Connection c = EmployeeApplication.getConnection();
             Statement s = c.createStatement()) {

            System.out.println("Connection created");
            System.out.println("Statement created");

            String query = "DELETE FROM emp WHERE id='103'";
            int rows = s.executeUpdate(query);

            System.out.println(rows + " record(s) deleted");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}


