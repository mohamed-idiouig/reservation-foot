package ma.est.foot.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

@WebFilter(urlPatterns = { "/admin", "/employee", "/cancel" })
public class AuthFilter implements Filter {
	public void doFilter(ServletRequest a, ServletResponse b, FilterChain c) throws IOException, ServletException {
		HttpServletRequest q = (HttpServletRequest) a;
		HttpServletResponse s = (HttpServletResponse) b;
		HttpSession x = q.getSession(false);
		if (x == null || x.getAttribute("user") == null) {
			s.sendRedirect(q.getContextPath() + "/login");
			return;
		}
		String role = (String) x.getAttribute("role");
		String path = q.getServletPath();
		if (path.equals("/admin") || path.equals("/cancel")) {
			if (!"ADMIN".equals(role)) {
				s.sendError(403);
				return;
			}
		} else if (path.equals("/employee") && !"EMPLOYE".equals(role) && !"ADMIN".equals(role)) {
			s.sendError(403);
			return;
		}
		c.doFilter(a, b);
	}
}
