package com.bank;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/resister")
public class resister extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        // Retrieve form parameters
        String username = req.getParameter("name");
        String Acc_no = req.getParameter("Acc");
        String branch = req.getParameter("banch");
        String mobile = req.getParameter("phone");
        String email = req.getParameter("email");
        String adhar = req.getParameter("adhar");
        String Userid = req.getParameter("userid");
        String pass = req.getParameter("cpassword");
        String add = req.getParameter("address");
        String region = req.getParameter("region");
        String city = req.getParameter("city");
        String State = req.getParameter("state");
        String Pincode = req.getParameter("pincode");
        String Country = req.getParameter("country");

        PrintWriter out = res.getWriter();
        res.setContentType("text/html");

        Connection con = null;
        PreparedStatement ps = null;
        PreparedStatement pi = null;

        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish a connection to the database
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank", "root", "Harsh@1645");

            // Create the table if it does not exist with reduced column sizes
            String Create = "CREATE TABLE IF NOT EXISTS resister_customer("
                    + "USERNAME VARCHAR(50), "          // Reduced from 100 to 50
                    + "ACCOUNT_NUMBER VARCHAR(20), "    // Reduced from 50 to 20
                    + "BRANCH VARCHAR(40), "            // Reduced from 60 to 40
                    + "PHONE_NO VARCHAR(15), "          // Reduced from 20 to 15
                    + "EMAIL VARCHAR(70), "             // Reduced from 100 to 70
                    + "ADHAR_NUMBER VARCHAR(12), "      // Reduced from 20 to 12
                    + "USER_ID VARCHAR(30), "           // Reduced from 50 to 30
                    + "PASSWORD VARCHAR(30), "          // Reduced from 50 to 30
                    + "ADDRESS VARCHAR(100), "          // Reduced from 150 to 100
                    + "REGION VARCHAR(20), "            // Reduced from 30 to 20
                    + "CITY VARCHAR(40), "              // Reduced from 50 to 40
                    + "STATE VARCHAR(40), "             // Reduced from 50 to 40
                    + "PINCODE VARCHAR(10), "           // Reduced from 20 to 10
                    + "COUNTRY VARCHAR(30))";           // Reduced from 50 to 30

            ps = con.prepareStatement(Create);
            ps.executeUpdate();

            // Insert data into the table
            String Insert = "INSERT INTO resister_customer("
                    + "USERNAME, ACCOUNT_NUMBER, BRANCH, PHONE_NO, EMAIL, ADHAR_NUMBER, USER_ID, PASSWORD, ADDRESS, REGION, CITY, STATE, PINCODE, COUNTRY) "
                    + "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            pi = con.prepareStatement(Insert);
            pi.setString(1, username);
            pi.setString(2, Acc_no);
            pi.setString(3, branch);
            pi.setString(4, mobile);
            pi.setString(5, email);
            pi.setString(6, adhar);
            pi.setString(7, Userid);
            pi.setString(8, pass);
            pi.setString(9, add);
            pi.setString(10, region);
            pi.setString(11, city);
            pi.setString(12, State);
            pi.setString(13, Pincode);
            pi.setString(14, Country);

            int tt = pi.executeUpdate();

            if (tt > 0) {
                out.print("Data inserted successfully into a single row.");
            } else {
                out.print("Failed to insert data.");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
        } finally {
            try {
                // Close resources
                if (pi != null) pi.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace(out);
            }
        }
    }
}