package ma.est.foot.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import ma.est.foot.dao.TerrainDAO;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
	protected void doGet(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
		HttpSession se = q.getSession(false);
		if (se == null || se.getAttribute("terrainId") == null) {
			s.sendRedirect(q.getContextPath() + "/");
			return;
		}
		try {
			q.setAttribute("terrain", new TerrainDAO().parId((int) se.getAttribute("terrainId")));
			q.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(q, s);
		} catch (Exception e) {
			throw new ServletException(e);
		}
	}
}
