package ma.est.foot.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import ma.est.foot.dao.ReservationDAO;

@WebServlet("/cancel")
public class CancelServlet extends HttpServlet {
	protected void doPost(HttpServletRequest q, HttpServletResponse s) throws IOException {
		try {
			new ReservationDAO().annuler(Integer.parseInt(q.getParameter("id")));
		} catch (Exception ignored) {
		}
		s.sendRedirect(q.getContextPath() + "/admin");
	}
}
