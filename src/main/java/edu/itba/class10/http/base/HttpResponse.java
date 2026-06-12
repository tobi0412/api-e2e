package edu.itba.class10.http.base;

import lombok.Builder;

@Builder
public record HttpResponse<T>(T data, int statusCode, String statusMessage) {
	public static <T> HttpResponse<T> error(final T data, final int statusCode, final String message) {
		return new HttpResponse<>(data, statusCode, message);
	}
}
