package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.XuekeleixingEntity;
import com.entity.view.XuekeleixingView;

import com.service.XuekeleixingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 学科类型
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
@RestController
@RequestMapping("/xuekeleixing")
public class XuekeleixingController {
    @Autowired
    private XuekeleixingService xuekeleixingService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XuekeleixingEntity xuekeleixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<XuekeleixingEntity> ew = new EntityWrapper<XuekeleixingEntity>();


        //查询结果
		PageUtils page = xuekeleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuekeleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,XuekeleixingEntity xuekeleixing, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<XuekeleixingEntity> ew = new EntityWrapper<XuekeleixingEntity>();

        //查询结果
		PageUtils page = xuekeleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuekeleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XuekeleixingEntity xuekeleixing){
       	EntityWrapper<XuekeleixingEntity> ew = new EntityWrapper<XuekeleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xuekeleixing, "xuekeleixing")); 
        return R.ok().put("data", xuekeleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XuekeleixingEntity xuekeleixing){
        EntityWrapper< XuekeleixingEntity> ew = new EntityWrapper< XuekeleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xuekeleixing, "xuekeleixing")); 
		XuekeleixingView xuekeleixingView =  xuekeleixingService.selectView(ew);
		return R.ok("查询学科类型成功").put("data", xuekeleixingView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XuekeleixingEntity xuekeleixing = xuekeleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xuekeleixing,deSens);
        return R.ok().put("data", xuekeleixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XuekeleixingEntity xuekeleixing = xuekeleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xuekeleixing,deSens);
        return R.ok().put("data", xuekeleixing);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody XuekeleixingEntity xuekeleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuekeleixing);
        xuekeleixingService.insert(xuekeleixing);
        return R.ok().put("data",xuekeleixing.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody XuekeleixingEntity xuekeleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuekeleixing);
        xuekeleixingService.insert(xuekeleixing);
        return R.ok().put("data",xuekeleixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody XuekeleixingEntity xuekeleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuekeleixing);
        //全部更新
        xuekeleixingService.updateById(xuekeleixing);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        xuekeleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
