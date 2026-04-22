package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 兼职信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
@TableName("jianzhixinxi")
public class JianzhixinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JianzhixinxiEntity() {
		
	}
	
	public JianzhixinxiEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 兼职名称
	 */
					
	private String jianzhimingcheng;
	
	/**
	 * 兼职岗位
	 */
					
	private String jianzhigangwei;
	
	/**
	 * 兼职类型
	 */
					
	private String jianzhileixing;
	
	/**
	 * 兼职区域
	 */
					
	private String jianzhiquyu;
	
	/**
	 * 封面
	 */
					
	private String fengmian;
	
	/**
	 * 兼职薪资
	 */
					
	private Double jianzhixinzi;
	
	/**
	 * 兼职时间
	 */
					
	private String jianzhishijian;
	
	/**
	 * 兼职要求
	 */
					
	private String jianzhiyaoqiu;
	
	/**
	 * 应聘指南
	 */
					
	private String yingpinzhinan;
	
	/**
	 * 企业账号
	 */
					
	private String qiyezhanghao;
	
	/**
	 * 企业名称
	 */
					
	private String qiyemingcheng;
	
	/**
	 * 企业类型
	 */
					
	private String qiyeleixing;
	
	/**
	 * 联系电话
	 */
					
	private String lianxidianhua;
	
	/**
	 * 发布时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date fabushijian;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date clicktime;
	
	/**
	 * 评论数
	 */
					
	private Integer discussnum;
	
	/**
	 * 收藏数
	 */
					
	private Integer storeupnum;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：兼职名称
	 */
	public void setJianzhimingcheng(String jianzhimingcheng) {
		this.jianzhimingcheng = jianzhimingcheng;
	}
	/**
	 * 获取：兼职名称
	 */
	public String getJianzhimingcheng() {
		return jianzhimingcheng;
	}
	/**
	 * 设置：兼职岗位
	 */
	public void setJianzhigangwei(String jianzhigangwei) {
		this.jianzhigangwei = jianzhigangwei;
	}
	/**
	 * 获取：兼职岗位
	 */
	public String getJianzhigangwei() {
		return jianzhigangwei;
	}
	/**
	 * 设置：兼职类型
	 */
	public void setJianzhileixing(String jianzhileixing) {
		this.jianzhileixing = jianzhileixing;
	}
	/**
	 * 获取：兼职类型
	 */
	public String getJianzhileixing() {
		return jianzhileixing;
	}
	/**
	 * 设置：兼职区域
	 */
	public void setJianzhiquyu(String jianzhiquyu) {
		this.jianzhiquyu = jianzhiquyu;
	}
	/**
	 * 获取：兼职区域
	 */
	public String getJianzhiquyu() {
		return jianzhiquyu;
	}
	/**
	 * 设置：封面
	 */
	public void setFengmian(String fengmian) {
		this.fengmian = fengmian;
	}
	/**
	 * 获取：封面
	 */
	public String getFengmian() {
		return fengmian;
	}
	/**
	 * 设置：兼职薪资
	 */
	public void setJianzhixinzi(Double jianzhixinzi) {
		this.jianzhixinzi = jianzhixinzi;
	}
	/**
	 * 获取：兼职薪资
	 */
	public Double getJianzhixinzi() {
		return jianzhixinzi;
	}
	/**
	 * 设置：兼职时间
	 */
	public void setJianzhishijian(String jianzhishijian) {
		this.jianzhishijian = jianzhishijian;
	}
	/**
	 * 获取：兼职时间
	 */
	public String getJianzhishijian() {
		return jianzhishijian;
	}
	/**
	 * 设置：兼职要求
	 */
	public void setJianzhiyaoqiu(String jianzhiyaoqiu) {
		this.jianzhiyaoqiu = jianzhiyaoqiu;
	}
	/**
	 * 获取：兼职要求
	 */
	public String getJianzhiyaoqiu() {
		return jianzhiyaoqiu;
	}
	/**
	 * 设置：应聘指南
	 */
	public void setYingpinzhinan(String yingpinzhinan) {
		this.yingpinzhinan = yingpinzhinan;
	}
	/**
	 * 获取：应聘指南
	 */
	public String getYingpinzhinan() {
		return yingpinzhinan;
	}
	/**
	 * 设置：企业账号
	 */
	public void setQiyezhanghao(String qiyezhanghao) {
		this.qiyezhanghao = qiyezhanghao;
	}
	/**
	 * 获取：企业账号
	 */
	public String getQiyezhanghao() {
		return qiyezhanghao;
	}
	/**
	 * 设置：企业名称
	 */
	public void setQiyemingcheng(String qiyemingcheng) {
		this.qiyemingcheng = qiyemingcheng;
	}
	/**
	 * 获取：企业名称
	 */
	public String getQiyemingcheng() {
		return qiyemingcheng;
	}
	/**
	 * 设置：企业类型
	 */
	public void setQiyeleixing(String qiyeleixing) {
		this.qiyeleixing = qiyeleixing;
	}
	/**
	 * 获取：企业类型
	 */
	public String getQiyeleixing() {
		return qiyeleixing;
	}
	/**
	 * 设置：联系电话
	 */
	public void setLianxidianhua(String lianxidianhua) {
		this.lianxidianhua = lianxidianhua;
	}
	/**
	 * 获取：联系电话
	 */
	public String getLianxidianhua() {
		return lianxidianhua;
	}
	/**
	 * 设置：发布时间
	 */
	public void setFabushijian(Date fabushijian) {
		this.fabushijian = fabushijian;
	}
	/**
	 * 获取：发布时间
	 */
	public Date getFabushijian() {
		return fabushijian;
	}
	/**
	 * 设置：最近点击时间
	 */
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
	/**
	 * 设置：评论数
	 */
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
	/**
	 * 设置：收藏数
	 */
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}

}
