package com.welcome;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/RegServlet")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException,ServletException {
		
		String user = req.getParameter("username");
		
		if(user.equals("admin") ) {
			HttpSession session = req.getSession();
			session.setAttribute("username", user);
			
			RequestDispatcher rd = req.getRequestDispatcher("abc.html");
			rd.forward(req, res);
		}else {
			
		}
	}

}
