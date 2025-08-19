package com.bank;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/info")
public class login extends HttpServlet {
		public void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException {
		    String name=req.getParameter("username");
		    String pass=req.getParameter("password");
		    PrintWriter out=res.getWriter();
		    HttpSession session=req.getSession();
		    session.setAttribute("user",name);
		    session.setAttribute("pass",pass);
		    try {
		    	Class.forName("com.mysql.cj.jdbc.Driver");
		    	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","Harsh@1645");
		    	PreparedStatement ps=con.prepareStatement("SELECT * FROM resister_customer WHERE USER_ID=? AND PASSWORD=?");
		    	ps.setString(1,name);
		    	ps.setString(2,pass);
		    	ResultSet sc=ps.executeQuery();
		    	if(sc.next()) {
		    		out.print("login sussfully");
		    	}
		    	else {
		    		out.print("login failed");
		    	}
		    }catch(Exception e) {
		    	out.print("faild tu login");
		    } 
		}
}
