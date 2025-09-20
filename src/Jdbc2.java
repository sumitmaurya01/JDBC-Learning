import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
public class Jdbc2 {
    public static void main(String[] args) throws SQLException {
       // load Driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        // connection
        String url="jdbc:mysql://localhost:3306/bank";
        String user="root";
        String pass="Sumit@@sql2101";
        Connection con = DriverManager.getConnection(url,user,pass);
        // query
//        PreparedStatement ps = con.prepareStatement("INSERT INTO accountHolder values('0905','Kash',585040)");
//        int i = ps.executeUpdate();
//        if(i>0){
//            System.out.println("updated");
//        }else{
//            System.out.println("Not updated");
//        }
       PreparedStatement ps= con.prepareStatement("DELETE From ACCOUNTHOLDER WHERE accountHolder='adit' ");
         int i=ps.executeUpdate();
        if(i>0) System.out.println("Successfully deleted");
        else System.out.println("failed to delete");
    }
}
