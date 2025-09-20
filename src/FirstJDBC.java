

import java.sql.*;

public class FirstJDBC {
    public static void main(String[] args) throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            e.getMessage();
        }
        Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","Sumit@@sql2101");
//       PreparedStatement ps = con.prepareStatement("Insert into AccountHolder values('12345','Anshul',23423)");
//        int i=ps.executeUpdate();
//        if(i>0) {
//            System.out.println("Success");
//        }
//        else {
//            System.out.println("can't");
//        }
        PreparedStatement stmt=con.prepareStatement("Select * from AccountHolder");
        ResultSet rst = stmt.executeQuery();
        System.out.printf("%-15s %-20s %-10s%n",
                "Account No", "Name", "Amount");
        while(rst.next()){
            String accountNo = rst.getString("accountNo");
            String name = rst.getString("accountHolder");
            int amount = rst.getInt("amount");
            System.out.printf("%-15s %-20s %-10d%n",
                    accountNo, name, amount);
        }

    }

}

