import java.sql.*;
class psp
{
public static void main(String args[])
{
try
{
Class.forName("com.mysql.cj.jdbc.Driver");
Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/hrdb","hr","hr");
System.out.println(connection);
Statement statement;
statement=connection.createStatement();
statement.executeUpdate("insert into designation (title) values('LiftMan')");        
statement.close();
connection.close();
System.out.println("Done");
}catch(Exception e)
{
System.out.println("Some Problem :"+e);
}
}
}