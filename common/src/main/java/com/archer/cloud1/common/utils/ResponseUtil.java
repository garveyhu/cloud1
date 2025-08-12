package com.archer.cloud1.common.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpResponse;
import reactor.core.publisher.Mono;

/**
 * Response工具
 *
 * @author Archer
 */
public class ResponseUtil {

	private static final ObjectMapper objectMapper = new ObjectMapper();

	public static Mono<Void> writeJsonResponse(ServerHttpResponse response, HttpStatus status, Object body) {
		response.setStatusCode(status);
		response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
		return toBytes(body)
				.flatMap(bytes -> {
					DataBuffer buffer = response.bufferFactory().wrap(bytes);
					return response.writeWith(Mono.just(buffer));
				});
	}

	public static Mono<byte[]> toBytes(Object obj) {
		return Mono.fromCallable(() -> objectMapper.writeValueAsBytes(obj))
				.onErrorMap(e -> new JsonProcessingException("JSON serialization error", e) {});
	}
}
