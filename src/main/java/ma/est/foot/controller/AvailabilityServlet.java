package ma.est.foot.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.time.*;
import ma.est.foot.service.ReservationService;

@WebServlet("/availability")
public class AvailabilityServlet extends HttpServlet {
	protected void doGet(HttpServletRequest q, HttpServletResponse s) throws IOException {
		s.setContentType("application/json;charset=UTF-8");
		try {
			int id = Integer.parseInt(q.getParameter("terrain"));
			LocalDate d = LocalDate.parse(q.getParameter("date"));
			var a = new ReservationService().disponibles(id, d);
			s.getWriter()
					.print("{\"slots\":["
							+ String.join(",", a.stream().map(x -> "\"" + x.toString().substring(0, 5) + "\"").toList())
							+ "]}");
		} catch (Exception e) {
			s.setStatus(400);
			s.getWriter().print("{\"slots\":[],\"error\":\"Date ou terrain invalide\"}");
		}
	}
}
