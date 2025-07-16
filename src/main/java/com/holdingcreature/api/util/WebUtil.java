package com.holdingcreature.api.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Collection;
import java.util.Enumeration;
import java.util.function.Function;

@Slf4j
public class WebUtil {

	public static String getQueryString(HttpServletRequest request) {
		StringBuilder sb = new StringBuilder();
		String elem = "";
		Enumeration<String> ee = request.getParameterNames();
		while (ee.hasMoreElements()) {
			elem = ee.nextElement();
			if (!request.getParameter(elem).equals("")) {
				if (sb.length() > 0) {
					sb.append("&");
				}
				sb.append(elem);
				sb.append("=");
				sb.append(request.getParameter(elem));
			}
		}
		return sb.toString();
	}

	public static String getRequestPayload(HttpServletRequest request) {
		String payload = null;
		if (request.getContentType() != null
				&& !request.getContentType().toLowerCase().contains("multipart/form-data")) {
			ContentCachingRequestWrapper requestWrapper = (ContentCachingRequestWrapper) request;
			payload = new String(requestWrapper.getContentAsByteArray());
		}
		return payload;
	}

	public static String getResponsePayload(HttpServletResponse response) {
		try {
			ContentCachingResponseWrapper responseWrapper = (ContentCachingResponseWrapper) response;
			return new String(responseWrapper.getContentAsByteArray());
		} catch (ClassCastException e) {
			log.error("Error Casting Response: ", e);
		}
		return null;
	}

	public static String getHeaders(Collection<String> headerNames, Function<String, String> headerValueResolver) {
		StringBuilder builder = new StringBuilder();
		for (String headerName : headerNames) {
			String header = headerValueResolver.apply(headerName);
			builder.append(headerName).append(" : ").append(header).append(", ");
		}
		return builder.deleteCharAt(builder.length() - 1).toString();
	}
}
