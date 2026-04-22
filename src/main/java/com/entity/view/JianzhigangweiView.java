package com.entity.view;

import com.entity.JianzhigangweiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 兼职岗位
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
@TableName("jianzhigangwei")
public class JianzhigangweiView  extends JianzhigangweiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public JianzhigangweiView(){
	}
 
 	public JianzhigangweiView(JianzhigangweiEntity jianzhigangweiEntity){
 	try {
			BeanUtils.copyProperties(this, jianzhigangweiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
