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
 * 学生信息表
 *
 * @author Archer
 */
@Data
@TableName(value = "stu_student_info")
public class StuStudentInfo {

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
	 * 所属班级ID
	 */
	private Long classId;

	/**
	 * 学生姓名
	 */
	private String name;

	/**
	 * 学生头像
	 */
	private String avatar;

	/**
	 * 学号
	 */
	private String studentNumber;

	/**
	 * 证件类型；1-中国居民身份证、2-港澳台通行证、3-护照、4-其他
	 */
	private Integer idCardType;

	/**
	 * 证件号码
	 */
	private String idCardNumber;

	/**
	 * 性别；1-男，2-女
	 */
	private Integer gender;

	/**
	 * 出生日期
	 */
	@JsonFormat(locale = "zh", pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date birthDate;

	/**
	 * 入学日期
	 */
	@JsonFormat(locale = "zh", pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date enrollmentDate;

	/**
	 * 关联家长ID
	 */
	private Long parentId;

	/**
	 * 状态；1-在读，2-休学，3-退学，4-毕业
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