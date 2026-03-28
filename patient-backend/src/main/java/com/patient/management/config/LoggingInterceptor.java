package com.patient.management.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.lang.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

/**
 * =============================================
 * LOGGING INTERCEPTOR
 * =============================================
 *
 * This class intercepts every API request to measure how long it takes.
 *
 * Tanglish: Ovoru API call-um evvalavu neram edukkuthu nu check panna idhu use aagum.
 * preHandle - Request varumbodhu time note pannum.
 * postHandle - Response pogumbodhu total time calculate panni log pannum.
 *
 * 💡 Interview Tip: Interceptors are best for cross-cutting concerns like logging or auth.
 */
@Component
public class LoggingInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(LoggingInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute("startTime", System.currentTimeMillis());
        return true; // Continue processing the request
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) {
        long startTime = (Long) request.getAttribute("startTime");
        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;
        
        logger.info("[API TIME] Method: {} | URI: {} | Time: {} ms", 
                request.getMethod(), request.getRequestURI(), executionTime);
    }
}
