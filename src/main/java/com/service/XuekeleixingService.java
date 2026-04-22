package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.XuekeleixingEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.XuekeleixingVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.XuekeleixingView;


/**
 * 学科类型
 *
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
public interface XuekeleixingService extends IService<XuekeleixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XuekeleixingVO> selectListVO(Wrapper<XuekeleixingEntity> wrapper);
   	
   	XuekeleixingVO selectVO(@Param("ew") Wrapper<XuekeleixingEntity> wrapper);
   	
   	List<XuekeleixingView> selectListView(Wrapper<XuekeleixingEntity> wrapper);
   	
   	XuekeleixingView selectView(@Param("ew") Wrapper<XuekeleixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XuekeleixingEntity> wrapper);

   	

}

