package ma.est.foot.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import ma.est.foot.dao.ReservationDAO;

@WebServlet("/employee")
public class EmployeeServlet extends HttpServlet {
	protected void doGet(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
		try {
			q.setAttribute("reservations", new ReservationDAO().toutes());
			q.getRequestDispatcher("/WEB-INF/views/employe/dashboard.jsp").forward(q, s);
		} catch (Exception e) {
			throw new ServletException(e);
		}
	}
}
