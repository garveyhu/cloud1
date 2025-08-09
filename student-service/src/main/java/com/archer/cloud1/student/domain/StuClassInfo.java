package com.archer.cloud1.student.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import lombok.Data;

import java.util.Date;

/**
 * 班级信息表
 *
 * @author Archer
 */
@Data
@TableName(value = "stu_class_info")
public class StuClassInfo {

	/**
	 * 主键ID
	 */
	@TableId(type = IdType.ASSIGN_ID)
	private Long id;

	/**
	 * 所属学校ID
	 */
	private Long schoolId;

	/**
	 * 所属年级ID
	 */
	private Long gradeId;

	/**
	 * 班级名称
	 */
	private String className;

	/**
	 * 班级编码
	 */
	private String classCode;

	/**
	 * 教室编号
	 */
	private String classRoom;

	/**
	 * 班主任ID
	 */
	private Long classTeacherId;

	/**
	 * 学生人数
	 */
	private Integer studentCount;

	/**
	 * 状态；1-启用，0-停用
	 */
	private Integer status;

	/**
	 * 创建人ID
	 */
	@TableField(fill = FieldFill.INSERT)
	private Long createId;

	/**
	 * 创建时间
	 */
	@JsonFormat(locale = "zh", pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@TableField(fill = FieldFill.INSERT)
	private Date createTime;

	/**
	 * 更新人ID
	 */
	@TableField(fill = FieldFill.INSERT_UPDATE)
	private Long updateId;

	/**
	 * 更新时间
	 */
	@JsonFormat(locale = "zh", pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@TableField(fill = FieldFill.INSERT_UPDATE)
	private Date updateTime;
}