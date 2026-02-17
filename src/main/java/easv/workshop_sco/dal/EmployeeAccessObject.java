package easv.workshop_sco.dal;

import com.microsoft.sqlserver.jdbc.SQLServerException;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EmployeeAccessObject {

    ConnectionManager cm;

    public EmployeeAccessObject()  {
        try {
            cm = new ConnectionManager();
        }
        catch (IOException i){
            System.out.println("error appeared");
        }
    }

    public void getEmployees(){
        try{

            Connection con = cm.getConnection(); // You must do figure this out, this won't work. Look at previous projects

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM employee");

            System.out.println(rs);


        }
        catch (SQLException e){
            System.out.println("pit pivo");
        }
    }
}
