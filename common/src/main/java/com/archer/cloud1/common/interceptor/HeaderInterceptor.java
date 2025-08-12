package com.archer.cloud1.common.interceptor;

import com.archer.cloud1.common.constants.Constants;
import com.archer.cloud1.common.context.SecurityContextHolder;
import com.archer.cloud1.common.entity.LoginUser;
import com.archer.cloud1.common.utils.TokenUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Optional;

/**
 * 请求头拦截器
 *
 * @author Archer
 */
@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnClass(WebMvcConfigurer.class)
public class HeaderInterceptor implements HandlerInterceptor {

	private final RedisTemplate<String, Object> redisTemplate;

	@Override
	public boolean preHandle(HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler) {
		String tokenId = request.getHeader(Constants.TOKEN_ID);

		Optional.ofNullable(tokenId)
				.filter(StringUtils::isNotBlank)
				.map(TokenUtil::getTokenKey)
				.map(redisTemplate.opsForValue()::get)
				.filter(LoginUser.class::isInstance)
				.map(LoginUser.class::cast)
				.map(user -> {
					SecurityContextHolder.setContext(new SecurityContextHolder.SecurityContext(user));
					return true;
				});

		return true;
	}

	@Override
	public void afterCompletion(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler, Exception e) {
		SecurityContextHolder.clear();
	}
}