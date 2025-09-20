import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
public class Jdbc3 {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        // load driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        // connection
        String url = "jdbc:mysql://localhost:3306/Bank";
        String user="root";
        String pass="Sumit@@sql2101";
        try(Connection con = DriverManager.getConnection(url,user,pass)) {
            System.out.println("Enter accNO,holder name and amount for adding new record");
            String accNo=scan.nextLine();
            String accHolder=scan.nextLine();
            int amt=scan.nextInt();
           try( PreparedStatement ps=con.prepareStatement("INSERT INTO account values(?,?,?)")){
               ps.setString(1,accNo);
               ps.setString(2,accHolder);
               ps.setInt(3,amt);
            int i = ps.executeUpdate();
            if(i>0){
                System.out.println("Success in updation");
            }
            else{
                System.out.println("Failed in updation");
            }}
           catch(SQLException e){
               System.out.println("Error in prepared statement");
           }

        }
        catch(SQLException e){
            System.out.println("error in establishing connection");
        }
        try(Connection con = DriverManager.getConnection(url,user,pass)){
            System.out.println(" printing the detail of the table");
            String query="Select * From account";
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                String acNO=rs.getString("accountNo");
                String acHolder=rs.getString("accountHolder");
                int amt=rs.getInt("amount");
                System.out.printf("%-15s %-15s %-15d\n",acNO,acHolder,amt);
            }

        }catch(SQLException e){
            System.out.println("Can't connect to sql");
        }

    }
}
