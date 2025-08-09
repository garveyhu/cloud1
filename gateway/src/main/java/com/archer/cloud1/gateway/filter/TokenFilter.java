package com.archer.cloud1.gateway.filter;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import com.archer.cloud1.common.constants.Constants;
import com.archer.cloud1.common.exception.CustomException;
import com.archer.cloud1.common.utils.TokenUtil;
import com.archer.cloud1.gateway.config.properties.IgnoreWhiteProperties;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * token过滤器
 *
 * @author Archer
 */
@Log4j2
@Component
@Order(-200)
@RequiredArgsConstructor
public class TokenFilter implements GlobalFilter {

	private final RedisTemplate<String, Object> redisTemplate;

	private final IgnoreWhiteProperties ignoreWhite;

	private final AntPathMatcher pathMatcher = new AntPathMatcher();

	@Value("${login.secret}")
	private String secret;

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		// step 1 白名单放行
		if (CollUtil.anyMatch(ignoreWhite.getWhites(), p -> pathMatcher.match(p, exchange.getRequest().getURI().getPath()))) {
			return chain.filter(exchange);
		}

		// step 2 解析token
		String token = TokenUtil.getToken(exchange.getRequest());
		if (StringUtils.isEmpty(token)) throw new CustomException("token为空");
		String tokenId;
		try {
			Claims claims = TokenUtil.parseToken(token, secret);
			tokenId = Convert.toStr(claims.get(Constants.TOKEN_ID));
		} catch (Exception e) {
			throw new CustomException("token错误");
		}

		// step 3 验证tokenId
		boolean exists = redisTemplate.hasKey(TokenUtil.getTokenKey(tokenId));
		if (!exists) throw new CustomException("token失效");

		// step 4 添加header
		exchange.getRequest().mutate()
				.header(Constants.TOKEN_ID, tokenId)
				.build();
		return chain.filter(exchange);
	}
}
