package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussningbosightEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussningbosightVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussningbosightView;


/**
 * ningbosight评论表
 *
 * @author 
 * @email 
 * @date 2025-04-08 14:27:25
 */
public interface DiscussningbosightService extends IService<DiscussningbosightEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussningbosightVO> selectListVO(Wrapper<DiscussningbosightEntity> wrapper);
   	
   	DiscussningbosightVO selectVO(@Param("ew") Wrapper<DiscussningbosightEntity> wrapper);
   	
   	List<DiscussningbosightView> selectListView(Wrapper<DiscussningbosightEntity> wrapper);
   	
   	DiscussningbosightView selectView(@Param("ew") Wrapper<DiscussningbosightEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussningbosightEntity> wrapper);

   	

}

