package ServletTask2;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertData extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        try {
            String id = req.getParameter("id");
            String name = req.getParameter("name");
            String password = req.getParameter("password");
            String role = req.getParameter("role");
            String mobileno = req.getParameter("mobileno");
            String loc = req.getParameter("loc");
            Connection connection = DBConnection.getDBconnect();
            String sql = "insert into userdetail values(?,?,?,?,?,?);";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, Integer.parseInt(id));
            statement.setString(2, name);
            statement.setString(3, password);
            statement.setString(4, role);
            statement.setLong(5, Long.parseLong(mobileno));
            statement.setString(6, loc);

            int val = statement.executeUpdate();
            PrintWriter out = res.getWriter();
            out.println(val + " row(s) inserted");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
