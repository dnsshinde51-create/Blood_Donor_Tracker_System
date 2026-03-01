package com.Blooddonor;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Logout")
public class logout extends HttpServlet{
	
	private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get existing session (DO NOT create new one)
        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();   // Destroy session completely
        }

        // Redirect to Register page
        response.sendRedirect(request.getContextPath() + "/register.html");
    }
}


