package com.nt.servlet;

import java.io.IOException;

import com.nt.dao.UserDAO;
import com.nt.model.User;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AddUserServlet extends HttpServlet {
	private UserDAO userDAO;

	public void init() {
		userDAO = new UserDAO();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		User newUser = new User(name, email);
		try {
			userDAO.insertUser(newUser);
		} catch (Exception e) {
			e.printStackTrace();
		}
		response.sendRedirect("list");
	}
}
