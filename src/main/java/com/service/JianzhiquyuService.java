package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JianzhiquyuEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JianzhiquyuVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JianzhiquyuView;


/**
 * 兼职区域
 *
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
public interface JianzhiquyuService extends IService<JianzhiquyuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JianzhiquyuVO> selectListVO(Wrapper<JianzhiquyuEntity> wrapper);
   	
   	JianzhiquyuVO selectVO(@Param("ew") Wrapper<JianzhiquyuEntity> wrapper);
   	
   	List<JianzhiquyuView> selectListView(Wrapper<JianzhiquyuEntity> wrapper);
   	
   	JianzhiquyuView selectView(@Param("ew") Wrapper<JianzhiquyuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JianzhiquyuEntity> wrapper);

   	

}

