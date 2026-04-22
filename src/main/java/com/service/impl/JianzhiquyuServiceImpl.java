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


import com.dao.JianzhiquyuDao;
import com.entity.JianzhiquyuEntity;
import com.service.JianzhiquyuService;
import com.entity.vo.JianzhiquyuVO;
import com.entity.view.JianzhiquyuView;

@Service("jianzhiquyuService")
public class JianzhiquyuServiceImpl extends ServiceImpl<JianzhiquyuDao, JianzhiquyuEntity> implements JianzhiquyuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JianzhiquyuEntity> page = this.selectPage(
                new Query<JianzhiquyuEntity>(params).getPage(),
                new EntityWrapper<JianzhiquyuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JianzhiquyuEntity> wrapper) {
		  Page<JianzhiquyuView> page =new Query<JianzhiquyuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JianzhiquyuVO> selectListVO(Wrapper<JianzhiquyuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JianzhiquyuVO selectVO(Wrapper<JianzhiquyuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JianzhiquyuView> selectListView(Wrapper<JianzhiquyuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JianzhiquyuView selectView(Wrapper<JianzhiquyuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
