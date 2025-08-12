package com.archer.cloud1.common.utils;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.github.pagehelper.Page;
import lombok.SneakyThrows;
import org.springframework.lang.NonNull;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Bean转换工具
 *
 * @author Archer
 */
public class BeanUtil {

	private static final ObjectMapper MAPPER = new ObjectMapper()
			.registerModule(new JavaTimeModule())
			.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

	/**
	 * bean转为json
	 *
	 * @param obj 对象
	 * @return json字符串
	 */
	@SneakyThrows
	public static String bean2Json(@NonNull Object obj) {
		StringWriter sw = new StringWriter();
		JsonGenerator gen = new JsonFactory().createGenerator(sw);
		MAPPER.writeValue(gen, obj);
		gen.close();
		return sw.toString();
	}

	/**
	 * json转为bean
	 *
	 * @param jsonStr  json字符串
	 * @param objClass 对象类
	 * @param <T>      对象类
	 * @return 对象
	 */
	@SneakyThrows
	public static <T> T json2Bean(@NonNull String jsonStr, @NonNull Class<T> objClass) {
		return MAPPER.readValue(jsonStr, objClass);
	}

	/**
	 * 将源对象S转换为目标对象T
	 *
	 * @param source   源对象
	 * @param objClass 目标类
	 * @param <S>      源对象类
	 * @param <T>      目标对象类
	 * @return 目标对象
	 */
	@SneakyThrows
	public static <S, T> T convertBean(@NonNull S source, @NonNull Class<T> objClass) {
		return MAPPER.convertValue(source, objClass);
	}

	/**
	 * 将源集合List<S>转换为目标集合List<T>
	 *
	 * @param sourceList 源集合
	 * @param objClass   目标类
	 * @param <S>        源对象类
	 * @param <T>        目标对象类
	 * @return 目标集合
	 */
	@SneakyThrows
	public static <S, T> List<T> convertList(@NonNull List<S> sourceList, @NonNull Class<T> objClass) {
		List<T> targetList = new ArrayList<>();
		sourceList.forEach(s -> targetList.add(convertBean(s, objClass)));
		return targetList;
	}

	/**
	 * 将源集合List<S>转换为目标集合List<T>
	 * 和covertList不同的是：这个方法可以保留PageHelper的分页信息
	 *
	 * @param sourceList 源集合
	 * @param objClass   目标类
	 * @param <S>        源对象类
	 * @param <T>        目标对象类
	 * @return 目标集合
	 */
	@SneakyThrows
	public static <S, T> Page<T> convertPage(@NonNull List<S> sourceList, @NonNull Class<T> objClass) {
		Page<S> sourcePage = (Page<S>) sourceList;
		Page<T> targetPage = new Page<>(sourcePage.getPageNum(), sourcePage.getPageSize());
		targetPage.setTotal(sourcePage.getTotal());
		List<T> targetList = new ArrayList<>();
		sourceList.forEach(s -> targetList.add(convertBean(s, objClass)));
		targetPage.addAll(targetList);

		return targetPage;
	}
}
