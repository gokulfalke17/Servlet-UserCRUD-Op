package com.nt.servlet;

import java.io.IOException;

import com.nt.dao.UserDAO;
import com.nt.model.User;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class UpdateUserServlet extends HttpServlet {
	private UserDAO userDAO;

	public void init() {
		userDAO = new UserDAO();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		String email = request.getParameter("email");

		User user = new User(id, name, email);
		try {
			userDAO.updateUser(user);
		} catch (Exception e) {
			e.printStackTrace();
		}
		response.sendRedirect("list");
	}
}
