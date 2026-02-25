import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class PortfolioServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>My Portfolio</title></head>");
        out.println("<body style='font-family:Arial;'>");

        out.println("<h1>Welcome to My Portfolio</h1>");
        out.println("<h2>Name: Deepak Ranjan Durga</h2>");
        out.println("<h3>Course: MCA</h3>");

        out.println("<h3>Skills:</h3>");
        out.println("<ul>");
        out.println("<li>Java</li>");
        out.println("<li>Servlet</li>");
        out.println("<li>HTML & CSS</li>");
        out.println("</ul>");

        out.println("<h3>Projects:</h3>");
        out.println("<p>Hotel Management System</p>");

        out.println("</body>");
        out.println("</html>");
    }
}