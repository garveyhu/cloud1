package com.archer.cloud1.auth.service.impl;

import cn.hutool.core.util.IdUtil;
import com.archer.cloud1.common.constants.Constants;
import com.archer.cloud1.common.entity.LoginUser;
import com.archer.cloud1.common.utils.TokenUtil;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * Token服务
 *
 * @author Archer
 */
@RefreshScope
@Service
public class TokenService {

	@Resource
	private RedisTemplate<String, Object> redisTemplate;

	@Value("${login.expireTime}")
	private int expireTime;

	@Value("${login.secret}")
	private String secret;

	/**
	 * 创建Token
	 *
	 * @param loginUser 登录用户信息
	 * @return Token
	 */
	public String createToken(LoginUser loginUser) {
		String tokenId = IdUtil.simpleUUID();
		loginUser.setTokenId(tokenId);
		String userKey = TokenUtil.getTokenKey(tokenId);
		redisTemplate.opsForValue().set(userKey, loginUser, expireTime, TimeUnit.MINUTES);

		Map<String, Object> claims = new HashMap<>();
		claims.put(Constants.TOKEN_ID, tokenId);

		return TokenUtil.createToken(claims, secret);
	}

	/**
	 * 删除Token
	 *
	 * @param tokenId Token ID
	 */
	public void deleteToken(String tokenId) {
		String userKey = TokenUtil.getTokenKey(tokenId);
		redisTemplate.delete(userKey);
	}
}
