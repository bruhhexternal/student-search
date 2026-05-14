import java.sql.*;
import java.util.Scanner;

public class StudentSearch {

    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con =
        DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/studentdb",
        "root",
        "root");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID : ");

        int id = sc.nextInt();

        PreparedStatement ps =
        con.prepareStatement(
        "select * from Student where id=?");

        ps.setInt(1,id);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){

            System.out.println("Student Found");

            System.out.println(
            rs.getInt(1)+" "+
            rs.getString(2)+" "+
            rs.getInt(3));

        }
        else{

            System.out.println("Record Not Found");
        }

        con.close();
    }
}