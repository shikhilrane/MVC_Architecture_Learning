// Controller

import DBConnection.DbConnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/regForm")
public class Register extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String myName = req.getParameter("name1");
        String myEmail = req.getParameter("email1");
        String myPassword = req.getParameter("pass1");
        String myCity = req.getParameter("city1");

        PrintWriter out = resp.getWriter();

        // Check for null or empty values
        if (myName == null || myName.trim().isEmpty() ||
            myEmail == null || myEmail.trim().isEmpty() ||
            myPassword == null || myPassword.trim().isEmpty() ||
            myCity == null || myCity.trim().isEmpty()) {
                resp.setContentType("text/html");
                out.println("<h3 style='color:red'> All fields are mandatory! Please fill all details. </h3>");
                RequestDispatcher rd = req.getRequestDispatcher("/register.html");
                rd.include(req, resp);
                return;  // Stop further processing
        }

        try{
            Connection con = DbConnection.getConnection();

            PreparedStatement ps = con.prepareStatement("insert into register values(?,?,?,?)");
            ps.setString(1, myName);
            ps.setString(2, myEmail);
            ps.setString(3, myPassword);
            ps.setString(4, myCity);

            int count = ps.executeUpdate();
            if (count > 0) {
                resp.setContentType("text/html");
                out.println("<h3 style='color:green'> User registered successfully!!! </h3>");
                RequestDispatcher rd = req.getRequestDispatcher("/login.html");
                rd.include(req,resp);
            }else {
                resp.setContentType("text/html");
                out.println("<h3 style='color:red'> User not registered due to some error </h3>");
                RequestDispatcher rd = req.getRequestDispatcher("/register.html");
                rd.include(req,resp);
            }
        } catch (Exception e) {
            resp.setContentType("text/html");
            out.println("<h3 style='color:red'> Exception occurred : " + e.getMessage() + "</h3>");
            RequestDispatcher rd = req.getRequestDispatcher("/register.html");
            rd.include(req,resp);
        }

    }
}
