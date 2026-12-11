package ma.est.foot.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
	protected void doPost(HttpServletRequest q, HttpServletResponse s) throws IOException {
		HttpSession x = q.getSession(false);
		if (x != null)
			x.invalidate();
		s.sendRedirect(q.getContextPath() + "/");
	}
}
