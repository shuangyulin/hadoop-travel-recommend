package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DiscussningbosightDao;
import com.entity.DiscussningbosightEntity;
import com.service.DiscussningbosightService;
import com.entity.vo.DiscussningbosightVO;
import com.entity.view.DiscussningbosightView;

@Service("discussningbosightService")
public class DiscussningbosightServiceImpl extends ServiceImpl<DiscussningbosightDao, DiscussningbosightEntity> implements DiscussningbosightService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussningbosightEntity> page = this.selectPage(
                new Query<DiscussningbosightEntity>(params).getPage(),
                new EntityWrapper<DiscussningbosightEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussningbosightEntity> wrapper) {
		  Page<DiscussningbosightView> page =new Query<DiscussningbosightView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussningbosightVO> selectListVO(Wrapper<DiscussningbosightEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussningbosightVO selectVO(Wrapper<DiscussningbosightEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussningbosightView> selectListView(Wrapper<DiscussningbosightEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussningbosightView selectView(Wrapper<DiscussningbosightEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
