package com.nt.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.nt.dao.UserDAO;
import com.nt.model.User;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ListUserServlet extends HttpServlet {
	private UserDAO userDAO;

	public void init() {
		userDAO = new UserDAO();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		List<User> listUsers = userDAO.selectAllUsers();
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");

		out.println("<!DOCTYPE html>");
		out.println("<html lang='en'>");
		out.println("<head>");
		out.println("<meta charset='UTF-8'>");
		out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");
		out.println("<title>User List</title>");
		out.println(
				"<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css' rel='stylesheet'>");
		out.println("<style>");
		out.println("body { background: linear-gradient(to right, #6a11cb, #2575fc); }");
		out.println(".card { border-radius: 20px; }");
		out.println(".btn-custom { border-radius: 50px; padding: 6px 15px; }");
		out.println("table th, table td { vertical-align: middle; text-align: center; }");
		out.println("</style>");
		out.println("</head>");
		out.println("<body>");

		out.println("<div class='container mt-5'>");
		out.println("<div class='card shadow-lg p-4'>");
		out.println("<h2 class='text-center text-primary mb-4'>User List</h2>");

		out.println("<div class='mb-3 text-end'>");
		out.println("<a href='adduser.html' class='btn btn-outline-success btn-custom shadow-sm'>Add New User</a>");
		out.println("</div>");

		out.println("<div class='table-responsive'>");
		out.println("<table class='table table-striped table-hover table-bordered align-middle'>");
		out.println("<thead class='table-dark text-center'>");
		out.println("<tr>");
		out.println("<th>ID</th>");
		out.println("<th>Name</th>");
		out.println("<th>Email</th>");
		out.println("<th>Actions</th>");
		out.println("</tr>");
		out.println("</thead>");
		out.println("<tbody>");

		for (User u : listUsers) {
			out.println("<tr>");
			out.println("<td><strong>" + u.getId() + "</strong></td>");
			out.println("<td>" + u.getName() + "</td>");
			out.println("<td>" + u.getEmail() + "</td>");
			out.println("<td>");
			out.println(
					"<a href='edit?id=" + u.getId() + "' class='btn btn-outline-warning btn-sm btn-custom me-2'>Edit</a>");
			out.println("<a href='delete?id=" + u.getId() + "' class='btn btn-outline-danger btn-sm btn-custom'>Delete</a>");
			out.println("</td>");
			out.println("</tr>");
		}

		out.println("</tbody>");
		out.println("</table>");
		out.println("</div>");

		out.println("<div class='text-center mt-3'>");
		out.println("<a href='index.html' class='btn btn-secondary btn-custom'>Back to Home</a>");
		out.println("</div>");

		out.println("</div>"); 
		out.println("</div>"); 

		out.println(
				"<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js'></script>");
		out.println("</body>");
		out.println("</html>");
	}
}
