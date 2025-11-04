package photo_shop;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/reg")
public class shopServlet extends HttpServlet{
	
	  
      public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
    	  
    	  try(PrintWriter out= res.getWriter();)
    	  {
    		  String name=req.getParameter("uname");
        	  String number=req.getParameter("unumber");
        	  String location=req.getParameter("Location");
        	  String date=req.getParameter("udate");
        	  String program=req.getParameter("program");
        	  
//        	  out.println("name "+" "+name);
//        	  out.println("number "+" "+number);
//        	  out.println("Location"+" "+location);
//        	  out.println("date"+" "+date);
//        	  out.println("event"+" "+program);
        	  
        	  Class.forName("com.mysql.cj.jdbc.Driver");
      	      Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/userdb","root","Ekesh@02");
      	      Statement stm =con.createStatement();
      	      
      	      String data=("insert into shop(uname, unumber, Location, udate, program) values ('"+name+"','"+number+ "','"+location+"','"+date+"','"+program+"');");
      	      int value=stm.executeUpdate(data);
      	      
      	      if(value==1)
      	    	  out.println("done");
      	     else
                out.println("insert failed");
    	  } 
    	  catch (SQLException e) {
			e.printStackTrace();
		  } catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
    	  
    	  
      }
}
