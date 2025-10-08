package com.holdingcreature.api.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import com.holdingcreature.api.util.WebUtil;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;

@Slf4j
@Component
public class RequestLoggingFilter extends GenericFilterBean {

	@Override
	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest currentRequest = (HttpServletRequest) servletRequest;
		HttpServletResponse currentResponse = (HttpServletResponse) servletResponse;
		ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(currentRequest);
		ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(currentResponse);
		chain.doFilter(wrappedRequest, wrappedResponse);
		logRequestResponse(wrappedRequest,wrappedResponse);
	}

	private void logRequestResponse(ContentCachingRequestWrapper request,ContentCachingResponseWrapper response) throws IOException {
		StringBuilder requestBuilder = new StringBuilder();
		requestBuilder.append("Type = ").append(request.getMethod()).append(", ");
		requestBuilder.append("Url = ").append(request.getRequestURL()).append(", ");
		requestBuilder.append("Headers[").append(WebUtil.getHeaders(Collections.list(request.getHeaderNames()), request::getHeader)).append("], ");
		requestBuilder.append("Parameters = ").append(WebUtil.getQueryString(request)).append(", ");
		requestBuilder.append("Request Payload = ").append(WebUtil.getRequestPayload(request)).append(", ");
		StringBuilder responseBuilder = new StringBuilder();
		responseBuilder.append("Headers[").append(WebUtil.getHeaders(response.getHeaderNames(), response::getHeader)).append("], ");
		responseBuilder.append("Response Payload = ").append(WebUtil.getResponsePayload(response));
		log.info("Request: {}, Response: {}", requestBuilder,responseBuilder);
		response.copyBodyToResponse();
	}
}