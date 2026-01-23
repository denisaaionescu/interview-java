package com.inginerie.software.common.user;

import com.inginerie.software.ejb.StudentBean;
import com.inginerie.software.ejb.UserBean;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

// This filter will intercept every request to the application
@WebFilter("/*")
public class UserSessionFilter implements Filter {

    @Inject
    UserBean userBean;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpSession session = httpRequest.getSession(false); // Get session if it exists

        // Logic: If user is logged in (remoteUser exists) AND we haven't set our custom session data yet
        if (httpRequest.getRemoteUser() != null && session != null && session.getAttribute("userContext") == null) {

            String email = httpRequest.getRemoteUser();

            // Fetch the extra info from your EJB
            UserSessionDto sessionUser = userBean.findUserContextByEmail(email);

            if (sessionUser != null) {
                session.setAttribute("sessionUser", sessionUser);
            }
        }

        // IMPORTANT: Always call chain.doFilter to let the request continue to the Servlet/JSP!
        chain.doFilter(request, response);
    }
}