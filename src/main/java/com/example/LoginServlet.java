package com.example;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("https://dev-1lgl8083cz4tpyil.us.auth0.com/authorize?" +
                "response_type=token&" +
                "client_id=R7VHP1HkKb37KS80kSiKdz0LpWlZ0aBk&" +
                "redirect_uri=http://localhost:8080/home.jsp");
    }
}
