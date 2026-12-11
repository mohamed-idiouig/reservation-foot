package ma.est.foot.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import ma.est.foot.service.AuthService;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	protected void doGet(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
		q.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(q, s);
	}

	protected void doPost(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
		try {
			var u = new AuthService().login(q.getParameter("email"), q.getParameter("password"));
			if (u == null) {
				q.setAttribute("error", "Identifiants incorrects.");
				doGet(q, s);
				return;
			}
			q.changeSessionId();
			q.getSession().setAttribute("user", u);
			q.getSession().setAttribute("role", u.getRole());
			s.sendRedirect(q.getContextPath() + (u.getRole().equals("ADMIN") ? "/admin" : "/employee"));
		} catch (Exception e) {
			throw new ServletException(e);
		}
	}
}
