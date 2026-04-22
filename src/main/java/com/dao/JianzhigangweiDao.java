package com.dao;

import com.entity.JianzhigangweiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JianzhigangweiVO;
import com.entity.view.JianzhigangweiView;


/**
 * 兼职岗位
 * 
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
public interface JianzhigangweiDao extends BaseMapper<JianzhigangweiEntity> {
	
	List<JianzhigangweiVO> selectListVO(@Param("ew") Wrapper<JianzhigangweiEntity> wrapper);
	
	JianzhigangweiVO selectVO(@Param("ew") Wrapper<JianzhigangweiEntity> wrapper);
	
	List<JianzhigangweiView> selectListView(@Param("ew") Wrapper<JianzhigangweiEntity> wrapper);

	List<JianzhigangweiView> selectListView(Pagination page,@Param("ew") Wrapper<JianzhigangweiEntity> wrapper);

	
	JianzhigangweiView selectView(@Param("ew") Wrapper<JianzhigangweiEntity> wrapper);
	

}
