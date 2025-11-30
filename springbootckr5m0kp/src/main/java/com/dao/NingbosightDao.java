package com.dao;

import com.entity.NingbosightEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.NingbosightVO;
import com.entity.view.NingbosightView;


/**
 * 宁波景点
 * 
 * @author 
 * @email 
 * @date 2025-04-08 14:27:24
 */
public interface NingbosightDao extends BaseMapper<NingbosightEntity> {
	
	List<NingbosightVO> selectListVO(@Param("ew") Wrapper<NingbosightEntity> wrapper);
	
	NingbosightVO selectVO(@Param("ew") Wrapper<NingbosightEntity> wrapper);
	
	List<NingbosightView> selectListView(@Param("ew") Wrapper<NingbosightEntity> wrapper);

	List<NingbosightView> selectListView(Pagination page,@Param("ew") Wrapper<NingbosightEntity> wrapper);

	
	NingbosightView selectView(@Param("ew") Wrapper<NingbosightEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<NingbosightEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<NingbosightEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<NingbosightEntity> wrapper);



}
