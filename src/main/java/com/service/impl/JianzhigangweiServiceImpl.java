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


import com.dao.JianzhigangweiDao;
import com.entity.JianzhigangweiEntity;
import com.service.JianzhigangweiService;
import com.entity.vo.JianzhigangweiVO;
import com.entity.view.JianzhigangweiView;

@Service("jianzhigangweiService")
public class JianzhigangweiServiceImpl extends ServiceImpl<JianzhigangweiDao, JianzhigangweiEntity> implements JianzhigangweiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JianzhigangweiEntity> page = this.selectPage(
                new Query<JianzhigangweiEntity>(params).getPage(),
                new EntityWrapper<JianzhigangweiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JianzhigangweiEntity> wrapper) {
		  Page<JianzhigangweiView> page =new Query<JianzhigangweiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JianzhigangweiVO> selectListVO(Wrapper<JianzhigangweiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JianzhigangweiVO selectVO(Wrapper<JianzhigangweiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JianzhigangweiView> selectListView(Wrapper<JianzhigangweiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JianzhigangweiView selectView(Wrapper<JianzhigangweiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
