package com.nt.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.nt.dao.UserDAO;
import com.nt.model.User;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class EditUserServlet extends HttpServlet {
	private UserDAO userDAO;

	public void init() {
		userDAO = new UserDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		User existingUser = userDAO.selectUser(id);

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		out.println("<!DOCTYPE html>");
		out.println("<html lang='en'>");
		out.println("<head>");
		out.println("<meta charset='UTF-8'>");
		out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");
		out.println("<title>Edit User</title>");
		out.println(
				"<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css' rel='stylesheet'>");
		out.println("</head>");
		out.println("<body class='bg-light d-flex justify-content-center align-items-center min-vh-100'>");

		out.println("<div class='card shadow-lg p-4 rounded-4' style='max-width: 500px; width: 100%;'>");
		out.println("<h2 class='text-center mb-4 text-primary fw-bold'>Edit User</h2>");

		out.println("<form action='update' method='post'>");
		out.println("<input type='hidden' name='id' value='" + existingUser.getId() + "'/>");

		out.println("<div class='mb-3'>");
		out.println("<label for='name' class='form-label fw-semibold'>Name</label>");
		out.println("<input type='text' id='name' name='name' class='form-control' value='" + existingUser.getName()
				+ "' required>");
		out.println("</div>");

		out.println("<div class='mb-3'>");
		out.println("<label for='email' class='form-label fw-semibold'>Email</label>");
		out.println("<input type='email' id='email' name='email' class='form-control' value='" + existingUser.getEmail()
				+ "' required>");
		out.println("</div>");

		out.println("<button type='submit' class='btn btn-outline-success w-100 fw-semibold'>Update User</button>");
		out.println("</form>");

		out.println("<div class='text-center mt-3'>");
		out.println("<a href='list' class='text-decoration-none fw-semibold text-secondary'>Back to List</a>");
		out.println("</div>");

		out.println("</div>"); 

		out.println(
				"<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js'></script>");
		out.println("</body>");
		out.println("</html>");
	}
}
