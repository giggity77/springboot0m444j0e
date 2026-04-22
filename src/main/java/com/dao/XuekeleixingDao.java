package com.dao;

import com.entity.XuekeleixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.XuekeleixingVO;
import com.entity.view.XuekeleixingView;


/**
 * 学科类型
 * 
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
public interface XuekeleixingDao extends BaseMapper<XuekeleixingEntity> {
	
	List<XuekeleixingVO> selectListVO(@Param("ew") Wrapper<XuekeleixingEntity> wrapper);
	
	XuekeleixingVO selectVO(@Param("ew") Wrapper<XuekeleixingEntity> wrapper);
	
	List<XuekeleixingView> selectListView(@Param("ew") Wrapper<XuekeleixingEntity> wrapper);

	List<XuekeleixingView> selectListView(Pagination page,@Param("ew") Wrapper<XuekeleixingEntity> wrapper);

	
	XuekeleixingView selectView(@Param("ew") Wrapper<XuekeleixingEntity> wrapper);
	

}
