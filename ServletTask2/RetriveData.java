package ServletTask2;

import ServletTask.UserDetails;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class RetriveData extends HttpServlet {

    ArrayList<User> list = new ArrayList<>();

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            list.clear();
            Connection connection = DBConnection.getDBconnect();
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("select * from userdetail");

            while (rs.next()) {
                list.add(new User(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getLong(5),
                        rs.getString(6)
                ));
            }
            String name = req.getParameter("name");
            String password = req.getParameter("password");

            User matchedUser = null;

            for (User u : list) {
                if (u.getUname().equals(name) && u.getPassword().equals(password)) {
                    matchedUser = u;
                    break;
                }
            }
            if (matchedUser != null) {
                String role = matchedUser.getRole();
                if (role.equalsIgnoreCase("user")) {
                    res.sendRedirect("Userpage.html");
                } else if (role.equalsIgnoreCase("admin")) {
                    res.sendRedirect("Adminpage.html");
                } else {
                    res.sendRedirect("WrongUser.html");
                }
            } else {
                res.sendRedirect("WrongUser.html");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

