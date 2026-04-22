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

import com.entity.MianshijieguoEntity;
import com.entity.view.MianshijieguoView;

import com.service.MianshijieguoService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 面试结果
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-17 12:00:13
 */
@RestController
@RequestMapping("/mianshijieguo")
public class MianshijieguoController {
    @Autowired
    private MianshijieguoService mianshijieguoService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,MianshijieguoEntity mianshijieguo,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("qiye")) {
			mianshijieguo.setQiyezhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("xuesheng")) {
			mianshijieguo.setShoujihao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<MianshijieguoEntity> ew = new EntityWrapper<MianshijieguoEntity>();


        //查询结果
		PageUtils page = mianshijieguoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, mianshijieguo), params), params));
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
    public R list(@RequestParam Map<String, Object> params,MianshijieguoEntity mianshijieguo, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<MianshijieguoEntity> ew = new EntityWrapper<MianshijieguoEntity>();

        //查询结果
		PageUtils page = mianshijieguoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, mianshijieguo), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( MianshijieguoEntity mianshijieguo){
       	EntityWrapper<MianshijieguoEntity> ew = new EntityWrapper<MianshijieguoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( mianshijieguo, "mianshijieguo")); 
        return R.ok().put("data", mianshijieguoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(MianshijieguoEntity mianshijieguo){
        EntityWrapper< MianshijieguoEntity> ew = new EntityWrapper< MianshijieguoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( mianshijieguo, "mianshijieguo")); 
		MianshijieguoView mianshijieguoView =  mianshijieguoService.selectView(ew);
		return R.ok("查询面试结果成功").put("data", mianshijieguoView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        MianshijieguoEntity mianshijieguo = mianshijieguoService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(mianshijieguo,deSens);
        return R.ok().put("data", mianshijieguo);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        MianshijieguoEntity mianshijieguo = mianshijieguoService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(mianshijieguo,deSens);
        return R.ok().put("data", mianshijieguo);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MianshijieguoEntity mianshijieguo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(mianshijieguo);
        mianshijieguoService.insert(mianshijieguo);
        return R.ok().put("data",mianshijieguo.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody MianshijieguoEntity mianshijieguo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(mianshijieguo);
        mianshijieguoService.insert(mianshijieguo);
        return R.ok().put("data",mianshijieguo.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody MianshijieguoEntity mianshijieguo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(mianshijieguo);
        //全部更新
        mianshijieguoService.updateById(mianshijieguo);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        mianshijieguoService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
