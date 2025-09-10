package myproject.mysocial;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MysocialApplication {

    //Initialize variables
    private static Connection conn;
    private static final String URL = "jdbc:mysql://localhost:3306/sMedia_db";
    private static final String USER = "aidan";
    private static final String PASSWORD = "1ntro2thaw3!c";
    private static Scanner scanner = new Scanner(System.in);
    static int userInput;
    public static void main(String[] args) {

        SpringApplication.run(MysocialApplication.class, args);
        MysocialApplication app = new MysocialApplication();

        try {

            while (userInput != 3) {
                //establish connection
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Successfully connected to database.");
                System.out.println("1. Create Account");
                System.out.println("2. Select User");
                System.out.println("3. Quit");
                userInput = Integer.parseInt(scanner.nextLine());
                switch (userInput) {
                    case 1 -> app.insertRecord();
                    case 2 -> app.selectRecord();
                    case 3 -> System.out.println("Exiting application.");
                    default -> System.out.println("Unrecognized command.");
                }
            }
            app.quit();
            //SQL INSERT statement
            //String sql = "INSERT INTO userInfo (username, password) VALUES (?, ?)";
            //Create PreparedStatement
            //PreparedStatement pstmt = conn.prepareStatement(sql);
            //Set values for the new user
            //pstmt.setString(1, "newUser");
            //pstmt.setString(2, "securePassword123");
            //Execute update
            //int rowsInserted = pstmt.executeUpdate();
            // if (rowsInserted > 0) {
            //     System.out.println("A new user was inserted successfully!");
            // }
            //Close resources
            //pstmt.close();
            //conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        //print classpath
        //System.out.println("Classpath: " + System.getProperty("java.class.path"));
    }

    public void insertRecord() throws SQLException {

        String sql = "INSERT INTO userInfo(username, password) VALUES (?, ?)";

        PreparedStatement pstmt = conn.prepareStatement(sql);
        System.out.println("Enter username");
        pstmt.setString(1, scanner.nextLine());

        System.out.println("Enter password");
        pstmt.setString(2, scanner.nextLine());

        int rows = pstmt.executeUpdate();

        if (rows > 0) {
            System.out.println("A new user was inserted successfully!");
        }
    }

    public void selectRecord() throws SQLException {
        String sql = "SELECT * FROM userInfo WHERE id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        System.out.println("Enter user id to search:");
        pstmt.setString(1, scanner.nextLine());

        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            System.out.println("User found:");
            System.out.println("Username: " + rs.getString("username"));
            System.out.println("Password: " + rs.getString("password"));
        }
    }

    public void quit() {
        System.exit(0);
    }

}
