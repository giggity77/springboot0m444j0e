package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JianzhigangweiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JianzhigangweiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JianzhigangweiView;


/**
 * 兼职岗位
 *
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
public interface JianzhigangweiService extends IService<JianzhigangweiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JianzhigangweiVO> selectListVO(Wrapper<JianzhigangweiEntity> wrapper);
   	
   	JianzhigangweiVO selectVO(@Param("ew") Wrapper<JianzhigangweiEntity> wrapper);
   	
   	List<JianzhigangweiView> selectListView(Wrapper<JianzhigangweiEntity> wrapper);
   	
   	JianzhigangweiView selectView(@Param("ew") Wrapper<JianzhigangweiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JianzhigangweiEntity> wrapper);

   	

}

