package com.example.demo.config;

import com.example.demo.logging.RequestBodyLoggingInterceptor;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	private final RequestBodyLoggingInterceptor requestBodyLoggingInterceptor;

	public WebConfig(RequestBodyLoggingInterceptor requestBodyLoggingInterceptor) {
		this.requestBodyLoggingInterceptor = requestBodyLoggingInterceptor;
	}

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(requestBodyLoggingInterceptor).addPathPatterns("/api/**");
	}
}
