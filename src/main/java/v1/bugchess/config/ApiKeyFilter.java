package v1.bugchess.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ApiKeyFilter extends OncePerRequestFilter {

   private final String apiKeyCorreta="";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String key = request.getHeader("X-API-Key");
        if (request.getMethod().equalsIgnoreCase("GET")) {
            filterChain.doFilter(request, response);
            return;
        }
        
        System.out.println("========================");
        System.out.println("KEY configurada: " + apiKeyCorreta);
        System.out.println("KEY recebida:    " + key);
        System.out.println("========================");

        if (key == null || !key.equals(apiKeyCorreta)) {

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");

            response.getWriter().write(
                "{\"erro\":\"API KEY inválida ou não informada\"}"
            );

            return;
        }

        filterChain.doFilter(request, response);
    }
}