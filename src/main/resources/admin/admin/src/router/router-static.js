import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import news from '@/views/modules/news/list'
	import jianzhiquyu from '@/views/modules/jianzhiquyu/list'
	import xuesheng from '@/views/modules/xuesheng/list'
	import xuekeleixing from '@/views/modules/xuekeleixing/list'
	import shenqingjilu from '@/views/modules/shenqingjilu/list'
	import qiyeleixing from '@/views/modules/qiyeleixing/list'
	import jianzhigangwei from '@/views/modules/jianzhigangwei/list'
	import qiye from '@/views/modules/qiye/list'
	import forum from '@/views/modules/forum/list'
	import forumtype from '@/views/modules/forumtype/list'
	import chat from '@/views/modules/chat/list'
	import discussjianzhixinxi from '@/views/modules/discussjianzhixinxi/list'
	import jianzhixinxi from '@/views/modules/jianzhixinxi/list'
	import mianshijieguo from '@/views/modules/mianshijieguo/list'
	import config from '@/views/modules/config/list'
	import mianshitongzhi from '@/views/modules/mianshitongzhi/list'
	import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/news',
		name: '公告指南',
		component: news
	}
	,{
		path: '/jianzhiquyu',
		name: '兼职区域',
		component: jianzhiquyu
	}
	,{
		path: '/xuesheng',
		name: '学生',
		component: xuesheng
	}
	,{
		path: '/xuekeleixing',
		name: '学科类型',
		component: xuekeleixing
	}
	,{
		path: '/shenqingjilu',
		name: '申请记录',
		component: shenqingjilu
	}
	,{
		path: '/qiyeleixing',
		name: '企业类型',
		component: qiyeleixing
	}
	,{
		path: '/jianzhigangwei',
		name: '兼职岗位',
		component: jianzhigangwei
	}
	,{
		path: '/qiye',
		name: '企业',
		component: qiye
	}
	,{
		path: '/forum',
		name: '兼职论坛',
		component: forum
	}
	,{
		path: '/forumtype',
		name: '论坛分类',
		component: forumtype
	}
	,{
		path: '/chat',
		name: '投诉反馈',
		component: chat
	}
	,{
		path: '/discussjianzhixinxi',
		name: '兼职信息评论',
		component: discussjianzhixinxi
	}
	,{
		path: '/jianzhixinxi',
		name: '兼职信息',
		component: jianzhixinxi
	}
	,{
		path: '/mianshijieguo',
		name: '面试结果',
		component: mianshijieguo
	}
	,{
		path: '/config',
		name: '轮播图管理',
		component: config
	}
	,{
		path: '/mianshitongzhi',
		name: '面试通知',
		component: mianshitongzhi
	}
	,{
		path: '/newstype',
		name: '公告指南分类',
		component: newstype
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
