package md.asigurari.backoffice.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import lombok.RequiredArgsConstructor;
import md.asigurari.backoffice.entity.User;
import md.asigurari.backoffice.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@RequiredArgsConstructor
public class AuthenticatedUserValidationFilter extends OncePerRequestFilter {

    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication instanceof JwtAuthenticationToken jwtAuth && authentication.isAuthenticated()) {
            String username = resolveUsername(jwtAuth);
//            boolean hasUserRole = authentication.getAuthorities().stream()
//                    .anyMatch(grantedAuthority ->
//                            "ROLE_USER".equals(grantedAuthority.getAuthority())
//                                    || "USER".equals(grantedAuthority.getAuthority()));

            boolean userExists = StringUtils.hasText(username)
                    && userRepository.findByUsernameIgnoreCase(username).isPresent();

            if (!userExists) {
              userRepository.save(User.builder().username(username).email(resolveEmail(jwtAuth)).build());
            }
        }

        filterChain.doFilter(request, response);
    }

    private String resolveUsername(JwtAuthenticationToken jwtAuthenticationToken) {
        String preferredUsername = jwtAuthenticationToken.getToken().getClaimAsString("sub");
        if (StringUtils.hasText(preferredUsername)) {
            return preferredUsername;
        }
        String email = jwtAuthenticationToken.getToken().getClaimAsString("preferred_username");
        if (StringUtils.hasText(email)) {
            return email;
        }
        return jwtAuthenticationToken.getName();
    }

    private String resolveEmail(JwtAuthenticationToken jwtAuthenticationToken) {
        String email = jwtAuthenticationToken.getToken().getClaimAsString("email");
        if (StringUtils.hasText(email)) {
            return email;
        }
        return jwtAuthenticationToken.getName();
    }
}
