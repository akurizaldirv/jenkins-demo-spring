package org.von.jenkinsdemospring.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.von.jenkinsdemospring.service.AppLogService;

import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class AppLogInterceptor implements HandlerInterceptor {
    private final AppLogService service;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String body = "";

        if (request instanceof ContentCachingRequestWrapper wrapper) {
            body = new String(wrapper.getContentAsByteArray(), StandardCharsets.UTF_8);
        }

        service.insertAuditLogRequest(request.getRemoteAddr(), String.valueOf(request.getRemotePort()), request.getRequestURI(), body);

//        return true;
        return HandlerInterceptor.super.preHandle(request, response, handler);
    }
}
