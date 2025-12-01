package dbconnector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseConnector {

    public static void createDatabase() {
        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/postgres",
                    "postgres",
                    "123"
            );

            Statement stmt = con.createStatement();
            stmt.executeUpdate("CREATE DATABASE studentservletcrud");

            stmt.close();
            con.close();

            System.out.println("Database studentservletcrud created!");
        }
        catch (Exception e) {
            System.out.println("Database already exists → " + e.getMessage());
        }
    }
}
