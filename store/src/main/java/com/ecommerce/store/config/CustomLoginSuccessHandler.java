package com.ecommerce.store.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;

/**
 * After successful login, routes users based on their role:
 * - ADMIN → /admin dashboard
 * - USER → / homepage
 *
 * If a non-admin logs in via the admin login page, they are
 * redirected back with an "access denied" error.
 */
@Component
public class CustomLoginSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {

        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());

        // Check if this login came from the admin login page
        String referer = request.getHeader("Referer");
        boolean isAdminLogin = (referer != null && referer.contains("/auth/admin-login"));

        if (isAdminLogin && !roles.contains("ROLE_ADMIN")) {
            // Non-admin tried to use admin login → kick them out
            request.getSession().invalidate();
            response.sendRedirect("/auth/admin-login?error=notadmin");
            return;
        }

        if (roles.contains("ROLE_ADMIN")) {
            response.sendRedirect("/admin");
        } else {
            response.sendRedirect("/");
        }
    }
}
