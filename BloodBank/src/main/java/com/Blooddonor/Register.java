package com.Blooddonor;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class Register extends HttpServlet {

	private static final String URL = "jdbc:mysql://localhost:3306/blood_tracker";
	private static final String USER = "root";
	private static final String PASS = "root";

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String fullname = request.getParameter("fullname");
		String email = request.getParameter("email");
		String contact = request.getParameter("contact");
		String bloodgroup = request.getParameter("bloodgroup");
		String gender = request.getParameter("gender");
		String city = request.getParameter("city");
		String password = request.getParameter("password");

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(URL, USER, PASS);

			// 🔍 Check duplicate email
			PreparedStatement psCheck = con.prepareStatement("SELECT email FROM donors WHERE email=?");
			psCheck.setString(1, email);
			ResultSet rs = psCheck.executeQuery();

			if (rs.next()) {

				out.println("<h3 style='color:red;text-align:center;'>Email Already Registered!</h3>");
				RequestDispatcher rd = request.getRequestDispatcher("register.html");
				rd.include(request, response);

			} else {

				PreparedStatement psInsert = con.prepareStatement(
						"INSERT INTO donors(fullname,email,contact,bloodgroup,gender,city,password) VALUES(?,?,?,?,?,?,?)");

				psInsert.setString(1, fullname);
				psInsert.setString(2, email);
				psInsert.setString(3, contact);
				psInsert.setString(4, bloodgroup);
				psInsert.setString(5, gender);
				psInsert.setString(6, city);
				psInsert.setString(7, password);

				int i = psInsert.executeUpdate();

				if (i > 0) {

					out.println(
							"<h3 style='color:green;text-align:center;'>Registration Successful! Please Login.</h3>");
					RequestDispatcher rd = request.getRequestDispatcher("login.html");
					rd.include(request, response);

				} else {

					out.println("<h3 style='color:red;text-align:center;'>Registration Failed!</h3>");
					RequestDispatcher rd = request.getRequestDispatcher("register.html");
					rd.include(request, response);
				}

				psInsert.close();
			}

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
		}
	}
}