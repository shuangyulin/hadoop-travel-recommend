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


import com.dao.NingbosightDao;
import com.entity.NingbosightEntity;
import com.service.NingbosightService;
import com.entity.vo.NingbosightVO;
import com.entity.view.NingbosightView;

@Service("ningbosightService")
public class NingbosightServiceImpl extends ServiceImpl<NingbosightDao, NingbosightEntity> implements NingbosightService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<NingbosightEntity> page = this.selectPage(
                new Query<NingbosightEntity>(params).getPage(),
                new EntityWrapper<NingbosightEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<NingbosightEntity> wrapper) {
		  Page<NingbosightView> page =new Query<NingbosightView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<NingbosightVO> selectListVO(Wrapper<NingbosightEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public NingbosightVO selectVO(Wrapper<NingbosightEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<NingbosightView> selectListView(Wrapper<NingbosightEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public NingbosightView selectView(Wrapper<NingbosightEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<NingbosightEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<NingbosightEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<NingbosightEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
