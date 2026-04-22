import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Forum from '../pages/forum/list'
import ForumAdd from '../pages/forum/add'
import ForumDetail from '../pages/forum/detail'
import MyForumList from '../pages/forum/myForumList'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import xueshengList from '../pages/xuesheng/list'
import xueshengDetail from '../pages/xuesheng/detail'
import xueshengAdd from '../pages/xuesheng/add'
import qiyeList from '../pages/qiye/list'
import qiyeDetail from '../pages/qiye/detail'
import qiyeAdd from '../pages/qiye/add'
import qiyeleixingList from '../pages/qiyeleixing/list'
import qiyeleixingDetail from '../pages/qiyeleixing/detail'
import qiyeleixingAdd from '../pages/qiyeleixing/add'
import xuekeleixingList from '../pages/xuekeleixing/list'
import xuekeleixingDetail from '../pages/xuekeleixing/detail'
import xuekeleixingAdd from '../pages/xuekeleixing/add'
import jianzhigangweiList from '../pages/jianzhigangwei/list'
import jianzhigangweiDetail from '../pages/jianzhigangwei/detail'
import jianzhigangweiAdd from '../pages/jianzhigangwei/add'
import jianzhiquyuList from '../pages/jianzhiquyu/list'
import jianzhiquyuDetail from '../pages/jianzhiquyu/detail'
import jianzhiquyuAdd from '../pages/jianzhiquyu/add'
import jianzhixinxiList from '../pages/jianzhixinxi/list'
import jianzhixinxiDetail from '../pages/jianzhixinxi/detail'
import jianzhixinxiAdd from '../pages/jianzhixinxi/add'
import shenqingjiluList from '../pages/shenqingjilu/list'
import shenqingjiluDetail from '../pages/shenqingjilu/detail'
import shenqingjiluAdd from '../pages/shenqingjilu/add'
import mianshitongzhiList from '../pages/mianshitongzhi/list'
import mianshitongzhiDetail from '../pages/mianshitongzhi/detail'
import mianshitongzhiAdd from '../pages/mianshitongzhi/add'
import mianshijieguoList from '../pages/mianshijieguo/list'
import mianshijieguoDetail from '../pages/mianshijieguo/detail'
import mianshijieguoAdd from '../pages/mianshijieguo/add'
import chatmessageList from '../pages/chatmessage/list'
import chatmessageDetail from '../pages/chatmessage/detail'
import chatmessageAdd from '../pages/chatmessage/add'
import friendList from '../pages/friend/list'
import friendDetail from '../pages/friend/detail'
import friendAdd from '../pages/friend/add'
import forumtypeList from '../pages/forumtype/list'
import forumtypeDetail from '../pages/forumtype/detail'
import forumtypeAdd from '../pages/forumtype/add'
import forumreportList from '../pages/forumreport/list'
import forumreportDetail from '../pages/forumreport/detail'
import forumreportAdd from '../pages/forumreport/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import discussjianzhixinxiList from '../pages/discussjianzhixinxi/list'
import discussjianzhixinxiDetail from '../pages/discussjianzhixinxi/detail'
import discussjianzhixinxiAdd from '../pages/discussjianzhixinxi/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'forum',
					component: Forum
				},
				{
					path: 'forumAdd',
					component: ForumAdd
				},
				{
					path: 'forumDetail',
					component: ForumDetail
				},
				{
					path: 'myForumList',
					component: MyForumList
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'xuesheng',
					component: xueshengList
				},
				{
					path: 'xueshengDetail',
					component: xueshengDetail
				},
				{
					path: 'xueshengAdd',
					component: xueshengAdd
				},
				{
					path: 'qiye',
					component: qiyeList
				},
				{
					path: 'qiyeDetail',
					component: qiyeDetail
				},
				{
					path: 'qiyeAdd',
					component: qiyeAdd
				},
				{
					path: 'qiyeleixing',
					component: qiyeleixingList
				},
				{
					path: 'qiyeleixingDetail',
					component: qiyeleixingDetail
				},
				{
					path: 'qiyeleixingAdd',
					component: qiyeleixingAdd
				},
				{
					path: 'xuekeleixing',
					component: xuekeleixingList
				},
				{
					path: 'xuekeleixingDetail',
					component: xuekeleixingDetail
				},
				{
					path: 'xuekeleixingAdd',
					component: xuekeleixingAdd
				},
				{
					path: 'jianzhigangwei',
					component: jianzhigangweiList
				},
				{
					path: 'jianzhigangweiDetail',
					component: jianzhigangweiDetail
				},
				{
					path: 'jianzhigangweiAdd',
					component: jianzhigangweiAdd
				},
				{
					path: 'jianzhiquyu',
					component: jianzhiquyuList
				},
				{
					path: 'jianzhiquyuDetail',
					component: jianzhiquyuDetail
				},
				{
					path: 'jianzhiquyuAdd',
					component: jianzhiquyuAdd
				},
				{
					path: 'jianzhixinxi',
					component: jianzhixinxiList
				},
				{
					path: 'jianzhixinxiDetail',
					component: jianzhixinxiDetail
				},
				{
					path: 'jianzhixinxiAdd',
					component: jianzhixinxiAdd
				},
				{
					path: 'shenqingjilu',
					component: shenqingjiluList
				},
				{
					path: 'shenqingjiluDetail',
					component: shenqingjiluDetail
				},
				{
					path: 'shenqingjiluAdd',
					component: shenqingjiluAdd
				},
				{
					path: 'mianshitongzhi',
					component: mianshitongzhiList
				},
				{
					path: 'mianshitongzhiDetail',
					component: mianshitongzhiDetail
				},
				{
					path: 'mianshitongzhiAdd',
					component: mianshitongzhiAdd
				},
				{
					path: 'mianshijieguo',
					component: mianshijieguoList
				},
				{
					path: 'mianshijieguoDetail',
					component: mianshijieguoDetail
				},
				{
					path: 'mianshijieguoAdd',
					component: mianshijieguoAdd
				},
				{
					path: 'chatmessage',
					component: chatmessageList
				},
				{
					path: 'chatmessageDetail',
					component: chatmessageDetail
				},
				{
					path: 'chatmessageAdd',
					component: chatmessageAdd
				},
				{
					path: 'friend',
					component: friendList
				},
				{
					path: 'friendDetail',
					component: friendDetail
				},
				{
					path: 'friendAdd',
					component: friendAdd
				},
				{
					path: 'forumtype',
					component: forumtypeList
				},
				{
					path: 'forumtypeDetail',
					component: forumtypeDetail
				},
				{
					path: 'forumtypeAdd',
					component: forumtypeAdd
				},
				{
					path: 'forumreport',
					component: forumreportList
				},
				{
					path: 'forumreportDetail',
					component: forumreportDetail
				},
				{
					path: 'forumreportAdd',
					component: forumreportAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
				{
					path: 'discussjianzhixinxi',
					component: discussjianzhixinxiList
				},
				{
					path: 'discussjianzhixinxiDetail',
					component: discussjianzhixinxiDetail
				},
				{
					path: 'discussjianzhixinxiAdd',
					component: discussjianzhixinxiAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
