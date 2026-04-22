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

import com.entity.QiyeleixingEntity;
import com.entity.view.QiyeleixingView;

import com.service.QiyeleixingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 企业类型
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-17 12:00:12
 */
@RestController
@RequestMapping("/qiyeleixing")
public class QiyeleixingController {
    @Autowired
    private QiyeleixingService qiyeleixingService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QiyeleixingEntity qiyeleixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QiyeleixingEntity> ew = new EntityWrapper<QiyeleixingEntity>();


        //查询结果
		PageUtils page = qiyeleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiyeleixing), params), params));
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
    public R list(@RequestParam Map<String, Object> params,QiyeleixingEntity qiyeleixing, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QiyeleixingEntity> ew = new EntityWrapper<QiyeleixingEntity>();

        //查询结果
		PageUtils page = qiyeleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiyeleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QiyeleixingEntity qiyeleixing){
       	EntityWrapper<QiyeleixingEntity> ew = new EntityWrapper<QiyeleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( qiyeleixing, "qiyeleixing")); 
        return R.ok().put("data", qiyeleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QiyeleixingEntity qiyeleixing){
        EntityWrapper< QiyeleixingEntity> ew = new EntityWrapper< QiyeleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( qiyeleixing, "qiyeleixing")); 
		QiyeleixingView qiyeleixingView =  qiyeleixingService.selectView(ew);
		return R.ok("查询企业类型成功").put("data", qiyeleixingView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QiyeleixingEntity qiyeleixing = qiyeleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(qiyeleixing,deSens);
        return R.ok().put("data", qiyeleixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QiyeleixingEntity qiyeleixing = qiyeleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(qiyeleixing,deSens);
        return R.ok().put("data", qiyeleixing);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody QiyeleixingEntity qiyeleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qiyeleixing);
        qiyeleixingService.insert(qiyeleixing);
        return R.ok().put("data",qiyeleixing.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody QiyeleixingEntity qiyeleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qiyeleixing);
        qiyeleixingService.insert(qiyeleixing);
        return R.ok().put("data",qiyeleixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody QiyeleixingEntity qiyeleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qiyeleixing);
        //全部更新
        qiyeleixingService.updateById(qiyeleixing);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        qiyeleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
