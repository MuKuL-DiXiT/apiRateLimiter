package com.sarl.ratelimiter.interceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.sarl.ratelimiter.service.RateLimiterService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RateLimiterInterceptor implements HandlerInterceptor{
	@Autowired
	private RateLimiterService rateLimiterService;
	
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception{
		System.out.println("not working");
		String ip = request.getRemoteAddr();
		boolean flag1 = rateLimiterService.personalCheck(ip), flag2 = false;
		if(flag1) flag2 = rateLimiterService.globalCheck();
		if(!flag1) {
			response.setStatus(429);
			response.getWriter().write("Too many request at the same time!");
			return false;
		}
		if(!flag2) {
			response.setStatus(429);
			response.getWriter().write("Limit reached, try after some time!");
			return false;
		}
		return true;
	}
}
