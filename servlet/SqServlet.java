package servlet;



import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class SqServlet extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void service(HttpServletRequest req,
            HttpServletResponse resp) throws IOException {
		int square=0;
		Cookie[] cookieJar = req.getCookies();
		for(Cookie c: cookieJar) {
			 if(c.getName().equals("total")) {
				 square = Integer.parseInt(c.getValue()); 
				 square = square*square;
			 }
		}
		
		resp.getWriter().println("<h1>The Square is "+square+"</h1>");
	}
}