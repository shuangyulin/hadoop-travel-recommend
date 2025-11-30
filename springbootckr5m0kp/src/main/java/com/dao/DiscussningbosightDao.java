package com.dao;

import com.entity.DiscussningbosightEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussningbosightVO;
import com.entity.view.DiscussningbosightView;


/**
 * ningbosight评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-08 14:27:25
 */
public interface DiscussningbosightDao extends BaseMapper<DiscussningbosightEntity> {
	
	List<DiscussningbosightVO> selectListVO(@Param("ew") Wrapper<DiscussningbosightEntity> wrapper);
	
	DiscussningbosightVO selectVO(@Param("ew") Wrapper<DiscussningbosightEntity> wrapper);
	
	List<DiscussningbosightView> selectListView(@Param("ew") Wrapper<DiscussningbosightEntity> wrapper);

	List<DiscussningbosightView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussningbosightEntity> wrapper);

	
	DiscussningbosightView selectView(@Param("ew") Wrapper<DiscussningbosightEntity> wrapper);
	

}
