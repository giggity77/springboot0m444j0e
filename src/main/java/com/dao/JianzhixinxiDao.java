package com.dao;

import com.entity.JianzhixinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JianzhixinxiVO;
import com.entity.view.JianzhixinxiView;


/**
 * 兼职信息
 * 
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
public interface JianzhixinxiDao extends BaseMapper<JianzhixinxiEntity> {
	
	List<JianzhixinxiVO> selectListVO(@Param("ew") Wrapper<JianzhixinxiEntity> wrapper);
	
	JianzhixinxiVO selectVO(@Param("ew") Wrapper<JianzhixinxiEntity> wrapper);
	
	List<JianzhixinxiView> selectListView(@Param("ew") Wrapper<JianzhixinxiEntity> wrapper);

	List<JianzhixinxiView> selectListView(Pagination page,@Param("ew") Wrapper<JianzhixinxiEntity> wrapper);

	
	JianzhixinxiView selectView(@Param("ew") Wrapper<JianzhixinxiEntity> wrapper);
	

}
