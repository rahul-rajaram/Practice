package com.dev.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.beans.Encoder;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Base64;

@WebServlet("/hello")
public class ServletEg extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        // Hello
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>" + "Hello World!" + "</h1>");
        out.println("</body></html>");
    }
}