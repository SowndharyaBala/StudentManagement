package com.studentcrud;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



@WebServlet("/viewStudent")
public class ViewStudentServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException,ServletException {
		
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
	
		
		try {
			Connection con = DBUtil.getConnection();
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("select * from student");
			
			out.println("<h2>Student List </h2>");
			out.println("<table border = \"1\"> <tr>"
					+ "<th> ID </th>    "
					+ "<th>Name</th>"
					+ "<th>Email</th>"
					+ "<th>Course</th></tr>");
			
			while(rs.next()) {
				out.println("<tr><td>" + rs.getInt("id") + "</td>"   
								+ "<td>" + rs.getString("name") + "</td>"
								+ "<td>" + rs.getString("email") + "</td>"
								+ "<td>" + rs.getString("course") + "</td></tr>");
			};

			out.println("</table");
		
		}catch(Exception e) {
			System.out.println(e);
		}
	}

}
