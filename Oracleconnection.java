package assignmentNO5;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;



public class Oracleconnection {
  public  void main(String[]args)throws Exception,ClassNotFoundException{
		
		Class.forName("oracle.jdbc.driver.oracleDriver");
		
		Connection con =DriverManager.getConnection("jdbc: oracle:thin@localhost:1521:orc","kalyanidahatonde2262@gmail.com","");
Statement st=con.createStatement();

String query ="select * from employee";
		
		 ResultSet rs=st.executeQuery(query);
		while(rs.next()) {
			System.out.println(rs.getString(1)+" "+rs.getInt(2));
			
			
			
		}
	}



}


