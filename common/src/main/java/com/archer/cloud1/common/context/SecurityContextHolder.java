package com.archer.cloud1.common.context;

import com.alibaba.ttl.TransmittableThreadLocal;
import com.archer.cloud1.common.entity.LoginUser;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 安全上下文信息
 *
 * @author Archer
 */
public class SecurityContextHolder {

	private static final TransmittableThreadLocal<SecurityContext> contextHolder = new TransmittableThreadLocal<>();

	public static void setContext(SecurityContext context) {
		contextHolder.set(context);
	}

	public static SecurityContext getContext() {
		return contextHolder.get();
	}

	public static void clear() {
		contextHolder.remove();
	}

	@Data
	@AllArgsConstructor
	public static class SecurityContext {
		private LoginUser loginUser;
	}
}
