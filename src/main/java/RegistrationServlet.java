import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {

    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("username");
        String emailid = request.getParameter("email");
        String pass = request.getParameter("password");		

        // Set response type so the browser renders HTML
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        Connection connection = null;
        PreparedStatement pstmnt = null;

        try {
            // Loading driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            String password = "Samridh@50867"; // Note: Consider moving this to a config file
            String user = "root";
            String url = "jdbc:mysql://localhost:3306/registrationdetails";
            
            connection = DriverManager.getConnection(url, user, password);
            pstmnt = connection.prepareStatement("INSERT INTO personalinfo (uname,email,password) VALUES (?,?,?)");
            pstmnt.setString(1, name);
            pstmnt.setString(2, emailid);
            // Note: In a production environment, 'pass' should be hashed before saving!
            pstmnt.setString(3, pass);
            
            int rowAffected = pstmnt.executeUpdate();
            
            if (rowAffected != 0) {
                out.println("<!DOCTYPE html>");
                out.println("<html lang='en'>");
                out.println("<head>");
                out.println("    <meta charset='UTF-8'>");
                out.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
                out.println("    <title>Registration Successful</title>");
                out.println("    <style>");
                out.println("        /* Base Reset and Responsive Layout */");
                out.println("        body {");
                out.println("            margin: 0;");
                out.println("            padding: 0;");
                out.println("            font-family: 'Helvetica Neue', Helvetica, Arial, sans-serif;");
                out.println("            background-color: #dbe0e4;");
                out.println("            background: radial-gradient(circle, #f4f6f8 0%, #dbe0e4 100%);");
                out.println("            height: 100vh;");
                out.println("            display: flex;");
                out.println("            justify-content: center;");
                out.println("            align-items: center;");
                out.println("        }");
                out.println("");
                out.println("        /* Container with 2011 structural box-shadows */");
                out.println("        .box-container {");
                out.println("            background: #f9f9f9;");
                out.println("            border: 1px solid #c3c9ce;");
                out.println("            border-radius: 8px;");
                out.println("            padding: 30px;");
                out.println("            width: 100%;");
                out.println("            max-width: 360px;");
                out.println("            box-sizing: border-box;");
                out.println("            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.15), inset 0 1px 0 #ffffff;");
                out.println("            margin: 20px;");
                out.println("            text-align: center; /* Center content for success message */");
                out.println("        }");
                out.println("");
                out.println("        h2 {");
                out.println("            color: #444;");
                out.println("            text-shadow: 0 1px 0 #ffffff;");
                out.println("            margin-top: 0;");
                out.println("            font-size: 24px;");
                out.println("            border-bottom: 1px solid #d4d4d4;");
                out.println("            padding-bottom: 15px;");
                out.println("            margin-bottom: 20px;");
                out.println("            box-shadow: 0 1px 0 #ffffff; ");
                out.println("        }");
                out.println("");
                out.println("        p.success-message {");
                out.println("            font-size: 15px;");
                out.println("            color: #555;");
                out.println("            text-shadow: 0 1px 0 #ffffff;");
                out.println("            line-height: 1.5;");
                out.println("            margin-bottom: 25px;");
                out.println("        }");
                out.println("");
                out.println("        /* Glossy Button */");
                out.println("        .btn {");
                out.println("            width: 100%;");
                out.println("            padding: 11px;");
                out.println("            font-size: 16px;");
                out.println("            font-weight: bold;");
                out.println("            color: #ffffff;");
                out.println("            text-shadow: 0 -1px 0 rgba(0, 0, 0, 0.3);");
                out.println("            border: 1px solid #2d6bce;");
                out.println("            border-radius: 5px;");
                out.println("            cursor: pointer;");
                out.println("            background: #4787ed;");
                out.println("            background: linear-gradient(to bottom, #72a5f5 0%, #4787ed 100%);");
                out.println("            box-shadow: inset 0 1px 0 rgba(255, 255, 255, 0.4), 0 2px 3px rgba(0, 0, 0, 0.1);");
                out.println("            transition: background 0.1s ease, box-shadow 0.1s ease;");
                out.println("        }");
                out.println("");
                out.println("        .btn:hover {");
                out.println("            background: #357ae8;");
                out.println("            background: linear-gradient(to bottom, #5d98f4 0%, #357ae8 100%);");
                out.println("        }");
                out.println("");
                out.println("        .btn:active {");
                out.println("            background: #2a65cb;");
                out.println("            border-color: #2151a3;");
                out.println("            box-shadow: inset 0 2px 5px rgba(0, 0, 0, 0.4);");
                out.println("            text-shadow: 0 1px 0 rgba(0, 0, 0, 0.3);");
                out.println("        }");
                out.println("    </style>");
                out.println("</head>");
                out.println("<body>");
                out.println("");
                out.println("    <div class='box-container'>");
                out.println("        <h2>Success!</h2>");
                out.println("        <p class='success-message'>");
                out.println("            Welcome, <strong>" + name + "</strong>!<br>");
                out.println("            You have successfully registered.");
                out.println("        </p>");
                out.println("        <form action='dashboard.jsp' method='GET'>");
                out.println("            <button type='submit' class='btn'>Continue to Login</button>");
                out.println("        </form>");
                out.println("    </div>");
                out.println("");
                out.println("</body>");
                out.println("</html>");
            } else {
                out.println("<h1>Cannot Register at this time. Please try again.</h1>");
            }
            
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            out.println("<h1>Database Driver Error</h1>");
        } catch (SQLException e) {
            e.printStackTrace();
            out.println("<h1>Database Connection Error</h1>");
        } finally {
            // Always close database resources in a finally block
            try {
                if (pstmnt != null) pstmnt.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            out.close();
        }
    }
}