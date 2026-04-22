package com.virtualstore.virtualbookstore.security;

import com.virtualstore.virtualbookstore.service.userdetailsservice;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    ApplicationContext context;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException
    {
//        String path = request.getServletPath();
//
//        // skip auth endpoints
//        if(path.startsWith("/auth")) {
//
//            filterChain.doFilter(request, response);
//
//            return;
//
//        }
        String authHeader = request.getHeader("Authorization");
        String token = null;
        String username = null;

        //check do we have anyauthorization header
        if(authHeader != null && authHeader.startsWith("Bearer "))
        {
            token = authHeader.substring(7);
            username = jwtUtil.extractUsername(token);
        }

//CHECKING IF THERE IS USERNAME and the object is already authenticated
if(username != null && SecurityContextHolder.getContext().getAuthentication() == null)
{
    UserDetails userDetails = context.getBean(userdetailsservice.class).loadUserByUsername(username);

    if(jwtUtil.validateToken(token,userDetails))
    {
        //after returning true it will move to Usernamepassword Authentication filter
        UsernamePasswordAuthenticationToken authtoken = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
        //authtoken know's about the user but it  also needs to know about the request bcz it contains lot of data
        authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authtoken); //by doing this you are adding the token in the chain
    }
}

        filterChain.doFilter(request, response);//the request will moves to next chain after JWT token
    }
}
