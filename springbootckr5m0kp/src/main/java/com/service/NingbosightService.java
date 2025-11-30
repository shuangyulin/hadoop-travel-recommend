package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.NingbosightEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.NingbosightVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.NingbosightView;


/**
 * 宁波景点
 *
 * @author 
 * @email 
 * @date 2025-04-08 14:27:24
 */
public interface NingbosightService extends IService<NingbosightEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<NingbosightVO> selectListVO(Wrapper<NingbosightEntity> wrapper);
   	
   	NingbosightVO selectVO(@Param("ew") Wrapper<NingbosightEntity> wrapper);
   	
   	List<NingbosightView> selectListView(Wrapper<NingbosightEntity> wrapper);
   	
   	NingbosightView selectView(@Param("ew") Wrapper<NingbosightEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<NingbosightEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<NingbosightEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<NingbosightEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<NingbosightEntity> wrapper);



}

