package com.archer.cloud1.common.utils;

import com.archer.cloud1.common.constants.CacheConstants;
import com.archer.cloud1.common.constants.Constants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.server.reactive.ServerHttpRequest;

import java.util.Map;

/**
 * Token工具
 *
 * @author Archer
 */
public class TokenUtil {

	/**
	 * 获取请求token
	 *
	 * @param request servlet请求
	 * @return token 令牌
	 */
	public static String getToken(HttpServletRequest request) {
		String token = request.getHeader(Constants.AUTHORIZATION_HEADER);
		if (StringUtils.isNotEmpty(token) && token.startsWith(Constants.TOKEN_PREFIX)) {
			token = token.replace(Constants.TOKEN_PREFIX, "");
		}
		return token;
	}

	/**
	 * 获取请求token
	 *
	 * @param request webflux请求
	 * @return token 令牌
	 */
	public static String getToken(ServerHttpRequest request) {
		String token = request.getHeaders().getFirst(Constants.AUTHORIZATION_HEADER);
		if (StringUtils.isNotEmpty(token) && token.startsWith(Constants.TOKEN_PREFIX)) {
			token = token.replaceFirst(Constants.TOKEN_PREFIX, StringUtils.EMPTY);
		}
		return token;
	}

	/**
	 * claims生成token
	 *
	 * @param claims 令牌数据
	 * @param secret 密钥
	 * @return token
	 */
	public static String createToken(Map<String, Object> claims, String secret) {
		return Jwts.builder()
				.claims(claims)
				.signWith(Keys.hmacShaKeyFor(secret.getBytes()))
				.compact();
	}

	/**
	 * token解析claims
	 *
	 * @param token  令牌
	 * @param secret 密钥
	 * @return claims
	 */
	public static Claims parseToken(String token, String secret) {
		return Jwts.parser()
				.verifyWith(Keys.hmacShaKeyFor(secret.getBytes()))
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}

	/**
	 * 获取Token Key
	 *
	 * @param uuid tokenId
	 * @return Token Key
	 */
	public static String getTokenKey(String uuid) {
		return CacheConstants.LOGIN_TOKEN_KEY + uuid;
	}
}
