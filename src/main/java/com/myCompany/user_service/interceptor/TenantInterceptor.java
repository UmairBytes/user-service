package com.myCompany.user_service.interceptor;

import com.myCompany.user_service.context.TenantContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
public class TenantInterceptor
        implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ){

        String tenant= request.getHeader("X-Tenant-ID");

        log.info("Incoming request for tenant {}",tenant);

        TenantContext.setTenant(tenant);

        return true;
    }


    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex
    ){

        log.info("Clearing tenant context {}",TenantContext.getTenant());

        TenantContext.clear();

    }

}
