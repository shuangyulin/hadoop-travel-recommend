package com.entity.view;

import com.entity.DiscussningbosightEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * ningbosight评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-08 14:27:25
 */
@TableName("discussningbosight")
public class DiscussningbosightView  extends DiscussningbosightEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussningbosightView(){
	}
 
 	public DiscussningbosightView(DiscussningbosightEntity discussningbosightEntity){
 	try {
			BeanUtils.copyProperties(this, discussningbosightEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
