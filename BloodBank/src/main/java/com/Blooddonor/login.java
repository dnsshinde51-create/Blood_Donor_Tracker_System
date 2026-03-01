package com.Blooddonor;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Login")
public class login extends HttpServlet {

	private static final String URL = "jdbc:mysql://localhost:3306/blood_tracker";
	private static final String USER = "root";
	private static final String PASS = "root";

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(URL, USER, PASS);

			PreparedStatement ps = con.prepareStatement("SELECT fullname FROM donors WHERE email=? AND password=?");

			ps.setString(1, email);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				// ✅ Create Session
				HttpSession session = request.getSession();
				session.setAttribute("userEmail", email);
				session.setAttribute("userName", rs.getString("fullname"));

				// ✅ Redirect to Dashboard
				response.sendRedirect(request.getContextPath() + "/dashboard.html");
				return;

			} else {

				// ❌ Invalid Login
				response.sendRedirect(request.getContextPath() + "/login.html?error=invalid");
				return;
			}

		} catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect(request.getContextPath() + "/login.html?error=server");
		}
	}
}
