package com.example.demo.logging;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

@Component
public class RequestBodyCachingFilter extends OncePerRequestFilter {

	private static final int CONTENT_CACHE_LIMIT = 1024 * 1024;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		if (request instanceof ContentCachingRequestWrapper) {
			filterChain.doFilter(request, response);
			return;
		}

		filterChain.doFilter(new ContentCachingRequestWrapper(request, CONTENT_CACHE_LIMIT), response);
	}
}
