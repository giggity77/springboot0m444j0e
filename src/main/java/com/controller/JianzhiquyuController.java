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

import com.entity.JianzhiquyuEntity;
import com.entity.view.JianzhiquyuView;

import com.service.JianzhiquyuService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 兼职区域
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
@RestController
@RequestMapping("/jianzhiquyu")
public class JianzhiquyuController {
    @Autowired
    private JianzhiquyuService jianzhiquyuService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JianzhiquyuEntity jianzhiquyu,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JianzhiquyuEntity> ew = new EntityWrapper<JianzhiquyuEntity>();


        //查询结果
		PageUtils page = jianzhiquyuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jianzhiquyu), params), params));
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
    public R list(@RequestParam Map<String, Object> params,JianzhiquyuEntity jianzhiquyu, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JianzhiquyuEntity> ew = new EntityWrapper<JianzhiquyuEntity>();

        //查询结果
		PageUtils page = jianzhiquyuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jianzhiquyu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JianzhiquyuEntity jianzhiquyu){
       	EntityWrapper<JianzhiquyuEntity> ew = new EntityWrapper<JianzhiquyuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jianzhiquyu, "jianzhiquyu")); 
        return R.ok().put("data", jianzhiquyuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JianzhiquyuEntity jianzhiquyu){
        EntityWrapper< JianzhiquyuEntity> ew = new EntityWrapper< JianzhiquyuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jianzhiquyu, "jianzhiquyu")); 
		JianzhiquyuView jianzhiquyuView =  jianzhiquyuService.selectView(ew);
		return R.ok("查询兼职区域成功").put("data", jianzhiquyuView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JianzhiquyuEntity jianzhiquyu = jianzhiquyuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jianzhiquyu,deSens);
        return R.ok().put("data", jianzhiquyu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JianzhiquyuEntity jianzhiquyu = jianzhiquyuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jianzhiquyu,deSens);
        return R.ok().put("data", jianzhiquyu);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JianzhiquyuEntity jianzhiquyu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jianzhiquyu);
        jianzhiquyuService.insert(jianzhiquyu);
        return R.ok().put("data",jianzhiquyu.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JianzhiquyuEntity jianzhiquyu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jianzhiquyu);
        jianzhiquyuService.insert(jianzhiquyu);
        return R.ok().put("data",jianzhiquyu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JianzhiquyuEntity jianzhiquyu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jianzhiquyu);
        //全部更新
        jianzhiquyuService.updateById(jianzhiquyu);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jianzhiquyuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
