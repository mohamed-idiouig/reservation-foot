package ma.est.foot.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.security.SecureRandom;
import java.util.Base64;

@WebFilter("/*")
public class CsrfFilter implements Filter {
	private static final SecureRandom RANDOM = new SecureRandom();

	public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest q = (HttpServletRequest) req;
		HttpServletResponse s = (HttpServletResponse) res;
		HttpSession session = q.getSession(true);
		if ("GET".equalsIgnoreCase(q.getMethod())) {
			if (session.getAttribute("csrfToken") == null) {
				byte[] b = new byte[32];
				RANDOM.nextBytes(b);
				session.setAttribute("csrfToken", Base64.getUrlEncoder().withoutPadding().encodeToString(b));
			}
		} else if ("POST".equalsIgnoreCase(q.getMethod())) {
			String expected = (String) session.getAttribute("csrfToken");
			String actual = q.getParameter("csrfToken");
			if (expected == null || actual == null
					|| !java.security.MessageDigest.isEqual(expected.getBytes(java.nio.charset.StandardCharsets.UTF_8),
							actual.getBytes(java.nio.charset.StandardCharsets.UTF_8))) {
				s.sendError(403, "Jeton CSRF invalide ou session expirée.");
				return;
			}
		}
		chain.doFilter(req, res);
	}
}
