package com.unify.voiceagent.voiceagent.security;

import com.unify.voiceagent.voiceagent.entity.Users;
import com.unify.voiceagent.voiceagent.repository.UsersRepository;
import com.unify.voiceagent.voiceagent.security.util.AuthUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final AuthUtils authUtil;
    private final UsersRepository usersRepository;
    private final HandlerExceptionResolver handlerExceptionResolver;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) {

        try{
            String authorizationHeader = request.getHeader("Authorization");
            if(authorizationHeader == null || !authorizationHeader.startsWith("Bearer")){
                filterChain.doFilter(request, response);
                return;
            }

            String token = authorizationHeader.split("Bearer ")[1];

            //verify the token
            //get user id from token
            //then set username password authentication token in the securityContextHolder

            Long userId = authUtil.userIdFromToken(token);

            if(userId == null){
                filterChain.doFilter(request, response);
            }
            Users user = usersRepository.findById(userId).orElseThrow(()-> new RuntimeException("no user found"));
            if(SecurityContextHolder.getContext().getAuthentication() == null){
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(user,null,null);
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }

            filterChain.doFilter(request, response);

        }catch(Exception ex){
            handlerExceptionResolver.resolveException(request, response, null, ex);
        }
    }
}
