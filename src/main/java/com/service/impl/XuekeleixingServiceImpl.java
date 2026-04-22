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


import com.dao.XuekeleixingDao;
import com.entity.XuekeleixingEntity;
import com.service.XuekeleixingService;
import com.entity.vo.XuekeleixingVO;
import com.entity.view.XuekeleixingView;

@Service("xuekeleixingService")
public class XuekeleixingServiceImpl extends ServiceImpl<XuekeleixingDao, XuekeleixingEntity> implements XuekeleixingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XuekeleixingEntity> page = this.selectPage(
                new Query<XuekeleixingEntity>(params).getPage(),
                new EntityWrapper<XuekeleixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XuekeleixingEntity> wrapper) {
		  Page<XuekeleixingView> page =new Query<XuekeleixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<XuekeleixingVO> selectListVO(Wrapper<XuekeleixingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XuekeleixingVO selectVO(Wrapper<XuekeleixingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XuekeleixingView> selectListView(Wrapper<XuekeleixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XuekeleixingView selectView(Wrapper<XuekeleixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
