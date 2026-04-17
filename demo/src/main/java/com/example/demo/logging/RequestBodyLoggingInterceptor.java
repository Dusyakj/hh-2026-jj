package com.example.demo.logging;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.util.ContentCachingRequestWrapper;

@Component
public class RequestBodyLoggingInterceptor implements HandlerInterceptor {

	private static final Logger log = LoggerFactory.getLogger(RequestBodyLoggingInterceptor.class);

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
		if (request instanceof ContentCachingRequestWrapper cachingRequest) {
			log.info("{} {} request body: {}", request.getMethod(), request.getRequestURI(), body(cachingRequest));
			return;
		}

		log.info("{} {} request body: <unavailable>", request.getMethod(), request.getRequestURI());
	}

	private String body(ContentCachingRequestWrapper request) {
		byte[] body = request.getContentAsByteArray();
		if (body.length == 0) {
			return "<empty>";
		}

		return new String(body, charset(request));
	}

	private Charset charset(HttpServletRequest request) {
		String encoding = request.getCharacterEncoding();
		if (encoding == null) {
			return StandardCharsets.UTF_8;
		}

		return Charset.forName(encoding);
	}
}
