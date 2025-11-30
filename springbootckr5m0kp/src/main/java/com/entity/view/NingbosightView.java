package com.entity.view;

import com.entity.NingbosightEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 宁波景点
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-08 14:27:24
 */
@TableName("ningbosight")
public class NingbosightView  extends NingbosightEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public NingbosightView(){
	}
 
 	public NingbosightView(NingbosightEntity ningbosightEntity){
 	try {
			BeanUtils.copyProperties(this, ningbosightEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
