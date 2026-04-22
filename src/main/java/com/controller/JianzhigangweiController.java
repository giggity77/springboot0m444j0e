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

import com.entity.JianzhigangweiEntity;
import com.entity.view.JianzhigangweiView;

import com.service.JianzhigangweiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 兼职岗位
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
@RestController
@RequestMapping("/jianzhigangwei")
public class JianzhigangweiController {
    @Autowired
    private JianzhigangweiService jianzhigangweiService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JianzhigangweiEntity jianzhigangwei,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JianzhigangweiEntity> ew = new EntityWrapper<JianzhigangweiEntity>();


        //查询结果
		PageUtils page = jianzhigangweiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jianzhigangwei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,JianzhigangweiEntity jianzhigangwei, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JianzhigangweiEntity> ew = new EntityWrapper<JianzhigangweiEntity>();

        //查询结果
		PageUtils page = jianzhigangweiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jianzhigangwei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JianzhigangweiEntity jianzhigangwei){
       	EntityWrapper<JianzhigangweiEntity> ew = new EntityWrapper<JianzhigangweiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jianzhigangwei, "jianzhigangwei")); 
        return R.ok().put("data", jianzhigangweiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JianzhigangweiEntity jianzhigangwei){
        EntityWrapper< JianzhigangweiEntity> ew = new EntityWrapper< JianzhigangweiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jianzhigangwei, "jianzhigangwei")); 
		JianzhigangweiView jianzhigangweiView =  jianzhigangweiService.selectView(ew);
		return R.ok("查询兼职岗位成功").put("data", jianzhigangweiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JianzhigangweiEntity jianzhigangwei = jianzhigangweiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jianzhigangwei,deSens);
        return R.ok().put("data", jianzhigangwei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JianzhigangweiEntity jianzhigangwei = jianzhigangweiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jianzhigangwei,deSens);
        return R.ok().put("data", jianzhigangwei);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JianzhigangweiEntity jianzhigangwei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jianzhigangwei);
        jianzhigangweiService.insert(jianzhigangwei);
        return R.ok().put("data",jianzhigangwei.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JianzhigangweiEntity jianzhigangwei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jianzhigangwei);
        jianzhigangweiService.insert(jianzhigangwei);
        return R.ok().put("data",jianzhigangwei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JianzhigangweiEntity jianzhigangwei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jianzhigangwei);
        //全部更新
        jianzhigangweiService.updateById(jianzhigangwei);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jianzhigangweiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
