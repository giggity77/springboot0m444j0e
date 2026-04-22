package com.dao;

import com.entity.JianzhiquyuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JianzhiquyuVO;
import com.entity.view.JianzhiquyuView;


/**
 * 兼职区域
 * 
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
public interface JianzhiquyuDao extends BaseMapper<JianzhiquyuEntity> {
	
	List<JianzhiquyuVO> selectListVO(@Param("ew") Wrapper<JianzhiquyuEntity> wrapper);
	
	JianzhiquyuVO selectVO(@Param("ew") Wrapper<JianzhiquyuEntity> wrapper);
	
	List<JianzhiquyuView> selectListView(@Param("ew") Wrapper<JianzhiquyuEntity> wrapper);

	List<JianzhiquyuView> selectListView(Pagination page,@Param("ew") Wrapper<JianzhiquyuEntity> wrapper);

	
	JianzhiquyuView selectView(@Param("ew") Wrapper<JianzhiquyuEntity> wrapper);
	

}
