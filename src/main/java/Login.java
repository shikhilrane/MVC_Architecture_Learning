// Controller

import DBConnection.DbConnection;
import Model.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/loginForm")
public class Login extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String myEmail = req.getParameter("email1");
        String myPassword = req.getParameter("pass1");

        PrintWriter out = resp.getWriter();

        try {
            Connection con = DbConnection.getConnection();

            PreparedStatement ps = con.prepareStatement("select * from register where email=? and password=?");
            ps.setString(1, myEmail);
            ps.setString(2, myPassword);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setCity(rs.getString("city"));

                HttpSession session = req.getSession();
                session.setAttribute("session_name", user);

                RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
                rd.include(req,resp);
            }else{
                resp.setContentType("text/html");
                out.println("<h3 style='color:red'>Email ID and Password didnt matched</h3>");
                RequestDispatcher rd = req.getRequestDispatcher("/login.html");
                rd.include(req,resp);
            }
        } catch (Exception e) {
            resp.setContentType("text/html");
            out.println("<h3 style='color:red'> Exception occurred : " + e.getMessage() + "</h3>");
            RequestDispatcher rd = req.getRequestDispatcher("/login.jsp");
            rd.include(req,resp);
        }
    }
}
