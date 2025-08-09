package com.archer.cloud1.gateway.handler;

import com.archer.cloud1.common.utils.ResponseUtil;
import com.archer.cloud1.common.vo.ResultVO;
import lombok.extern.log4j.Log4j2;
import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * 网关统一异常处理
 *
 * @author Archer
 */
@Log4j2
@Configuration
public class GatewayExceptionHandler implements ErrorWebExceptionHandler {

	@NonNull
	@Override
	public Mono<Void> handle(ServerWebExchange exchange, @NonNull Throwable e) {
		return ResponseUtil.writeJsonResponse(
				exchange.getResponse(),
				HttpStatus.INTERNAL_SERVER_ERROR,
				ResultVO.create(false, e.getMessage())
		);
	}
}
