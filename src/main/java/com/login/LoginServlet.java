//package com.login;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/LoginServlet")
//public class LoginServlet extends HttpServlet {
//
//    private static final long serialVersionUID = 1L;
//
//    protected void doPost(HttpServletRequest req, HttpServletResponse res)
//            throws ServletException, IOException {
//
//        res.setContentType("text/html");
//        PrintWriter out = res.getWriter();
//
//        String name = req.getParameter("username");
//
//        out.println("<html><body>");
//        out.println("<h2>Welcome, " + name + "!</h2>");
//        out.println("</body></html>");
//    }
//}
