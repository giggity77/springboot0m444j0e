<template>
	<div>

		<div class="container">
			<el-form class='rgs-form animate__animated animate__slideInLeft' v-if="pageFlag=='register'" ref="registerForm" :model="registerForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">基于协同过滤算法的高校兼职平台</p></div>
					<el-form-item class="list-item" v-if="tableName=='xuesheng'" prop="shoujihao">
						<div class="label" :class="changeRules('shoujihao')?'required':''">手机号：</div>
						<el-input v-model="registerForm.shoujihao"  placeholder="请输入手机号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='xuesheng'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='xuesheng'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='xuesheng'" prop="xueshengxingming">
						<div class="label" :class="changeRules('xueshengxingming')?'required':''">学生姓名：</div>
						<el-input v-model="registerForm.xueshengxingming"  placeholder="请输入学生姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='xuesheng'" prop="xingbie">
						<div class="label" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select v-model="registerForm.xingbie" placeholder="请选择性别" >
							<el-option
								v-for="(item,index) in xueshengxingbieOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='xuesheng'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="xueshengtouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='xuesheng'" prop="shenfenzhenghaoma">
						<div class="label" :class="changeRules('shenfenzhenghaoma')?'required':''">身份证号码：</div>
						<el-input v-model="registerForm.shenfenzhenghaoma"  placeholder="请输入身份证号码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='xuesheng'" prop="xuekeleixing">
						<div class="label" :class="changeRules('xuekeleixing')?'required':''">学科类型：</div>
						<el-select v-model="registerForm.xuekeleixing" placeholder="请选择学科类型" >
							<el-option
								v-for="(item,index) in xueshengxuekeleixingOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="qiyezhanghao">
						<div class="label" :class="changeRules('qiyezhanghao')?'required':''">企业账号：</div>
						<el-input v-model="registerForm.qiyezhanghao"  placeholder="请输入企业账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="qiyemingcheng">
						<div class="label" :class="changeRules('qiyemingcheng')?'required':''">企业名称：</div>
						<el-input v-model="registerForm.qiyemingcheng"  placeholder="请输入企业名称" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="fuzeren">
						<div class="label" :class="changeRules('fuzeren')?'required':''">负责人：</div>
						<el-input v-model="registerForm.fuzeren"  placeholder="请输入负责人" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="qiyetouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="lianxidianhua">
						<div class="label" :class="changeRules('lianxidianhua')?'required':''">联系电话：</div>
						<el-input v-model="registerForm.lianxidianhua"  placeholder="请输入联系电话" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="qiyeleixing">
						<div class="label" :class="changeRules('qiyeleixing')?'required':''">企业类型：</div>
						<el-select v-model="registerForm.qiyeleixing" placeholder="请选择企业类型" >
							<el-option
								v-for="(item,index) in qiyeqiyeleixingOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="yingyezhizhao">
						<div class="label" :class="changeRules('yingyezhizhao')?'required':''">营业执照：</div>
						<file-upload
							tip="点击上传营业执照"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.yingyezhizhao?registerForm.yingyezhizhao:''"
							@change="qiyeyingyezhizhaoUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="qiyejieshao">
						<div class="label" :class="changeRules('qiyejieshao')?'required':''">企业介绍：</div>
						<editor
							myQuillEditor="qiyejieshao"
							v-model="registerForm.qiyejieshao" 
							class="editor" 
							action="file/upload">
						</editor>
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<el-button class="register_btn" type="primary" @click="submitForm('registerForm')">注册</el-button>
						</div>
						<div class="register-btn2">
							<router-link class="has_btn" to="/login">已有账号，直接登录</router-link>
						</div>
					</div>
				</div>
				<div class="idea1"></div>
				<div class="idea2"></div>
			</el-form>
		</div>
	</div>
</div>
</template>

<script>
	import 'animate.css';

export default {
    //数据集合
    data() {
		return {
            pageFlag : '',
			tableName: '',
			registerForm: {},
			forgetForm: {},
			rules: {},
			requiredRules: {},
            xueshengxingbieOptions: [],
            xueshengxuekeleixingOptions: [],
            qiyeqiyeleixingOptions: [],
		}
    },
	mounted() {
		if(this.$route.query.pageFlag=='register'){
			this.tableName = this.$route.query.role;
			if(this.tableName=='xuesheng'){
				this.registerForm = {
					shoujihao: '',
					mima: '',
					mima2: '',
					xueshengxingming: '',
					xingbie: '',
					touxiang: '',
					shenfenzhenghaoma: '',
					xuekeleixing: '',
				}
			}
			if(this.tableName=='qiye'){
				this.registerForm = {
					qiyezhanghao: '',
					mima: '',
					mima2: '',
					qiyemingcheng: '',
					fuzeren: '',
					touxiang: '',
					lianxidianhua: '',
					qiyeleixing: '',
					qiyejieshao: '',
					yingyezhizhao: '',
					sfsh: '',
					shhf: '',
				}
			}
			if ('xuesheng' == this.tableName) {
				this.rules.shoujihao = [{ required: true, validator: this.$validate.isMobileNotNull, trigger: 'blur' }];
				this.requiredRules.shoujihao = [{ required: true, message: '请输入手机号', trigger: 'blur' }]
			}
			if ('xuesheng' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			this.xueshengxingbieOptions = "男,女".split(',');
			if ('xuesheng' == this.tableName) {
				this.rules.shenfenzhenghaoma = [{ required: true, validator: this.$validate.isIdCardNotNull, trigger: 'blur' }];
				this.requiredRules.shenfenzhenghaoma = [{ required: true, message: '请输入身份证号码', trigger: 'blur' }]
			}
			this.$http({
				url: `option/xuekeleixing/xuekeleixing`,
				method: "get",
				params: {}
			}).then(({ data }) => {
				if (data && data.code === 0) {
					this.xueshengxuekeleixingOptions = data.data;
				}
			});
			if ('qiye' == this.tableName) {
				this.rules.qiyezhanghao = [{ required: true, message: '请输入企业账号', trigger: 'blur' }];
				this.requiredRules.qiyezhanghao = [{ required: true, message: '请输入企业账号', trigger: 'blur' }]
			}
			if ('qiye' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('qiye' == this.tableName) {
				this.rules.lianxidianhua = [{ required: true, validator: this.$validate.isMobileNotNull, trigger: 'blur' }];
				this.requiredRules.lianxidianhua = [{ required: true, message: '请输入联系电话', trigger: 'blur' }]
			}
			this.$http({
				url: `option/qiyeleixing/qiyeleixing`,
				method: "get",
				params: {}
			}).then(({ data }) => {
				if (data && data.code === 0) {
					this.qiyeqiyeleixingOptions = data.data;
				}
			});
		}
	},
    created() {
		this.pageFlag = this.$route.query.pageFlag;
    },
    //方法集合
    methods: {
		changeRules(name){
			if(this.requiredRules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
        // 下二随
		xueshengtouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		qiyetouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		qiyeyingyezhizhaoUploadChange(fileUrls) {
			this.registerForm.yingyezhizhao = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},

		// 多级联动参数


		submitForm(formName) {
			this.$refs[formName].validate((valid) => {
				if (valid) {
					var url=this.tableName+"/register";
					if(`xuesheng` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					if(this.tableName=='qiye'){
						this.registerForm.sfsh = '待审核'
					}
					if(`qiye` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					this.$http.post(url, this.registerForm).then(res => {
						if (res.data.code === 0) {
							this.$message({
								message: '注册成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.$router.push('/login');
								}
							});
						} else {
							this.$message.error(res.data.msg);
						}
					});
				} else {
					return false;
				}
			});
		},
		resetForm(formName) {
			this.$refs[formName].resetFields();
		}
    }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.container {
		background: url(http://codegen.caihongy.cn/20241210/8b132b32c1614f979e4821b658461f89.jpg) center top / cover no-repeat;
		display: flex;
		width: 100%;
		min-height: 100vh;
		justify-content: flex-start;
		align-items: center;
		position: relative;
		background: url(http://codegen.caihongy.cn/20241210/8b132b32c1614f979e4821b658461f89.jpg) center top / cover no-repeat;
		.rgs-form {
			border-radius: 0;
			padding: 40px 20px 20px;
			box-shadow: 0 0px 0px rgba(64, 158, 255, .8);
			margin: 0 0 0 8%;
			z-index: 1;
			background: #fff;
			width: 33%;
			position: relative;
			height: auto;
			.rgs-form2 {
				width: 100%;
				.title {
					margin: 0 0 10px 0;
					color: #0f2530;
					font-weight: bold;
					width: 100%;
					font-size: 22px;
					line-height: 50px;
					text-align: center;
				}
				.subtitle {
					margin: 0 0 10px 0;
					text-shadow: 4px 4px 2px rgba(64, 158, 255, .5);
					color: rgba(64, 158, 255, 1);
					width: 100%;
					font-size: 20px;
					line-height: 44px;
					text-align: center;
				}
				.list-item {
					border: 1px solid #111;
					border-radius: 4px;
					padding: 0;
					margin: 0 auto 25px;
					width: 90%;
					height: auto;
					/deep/.el-form-item__content {
						display: flex;
						align-items: flex-start;
						.label {
							border-radius: 4px;
							z-index: 111;
							color: #fff;
							background: #70b4a6;
							width: 90px;
							font-size: 14px;
							line-height: 50px;
							text-align: center;
						}
						
						.required {
							position: relative;
						}
						.required::after{
							color: #fff;
							top: 0;
							left: 5px;
							line-height: 55px;
							position: absolute;
							content: "*";
						}
						.el-input {
							width: calc(100% - 100px);
						}
						.el-input .el-input__inner {
							border: 0px solid #fff;
							border-radius: 0 10px 10px 0;
							padding: 0 10px;
							outline: none;
							color: #666;
							width: 100%;
							font-size: 15px;
							height: 50px;
						}
						.el-input .el-input__inner:focus {
							border: 0px solid #157ED2;
							border-radius: 0 10px 10px 0;
							padding: 0 10px;
							outline: none;
							color: #000;
							width: 100%;
							font-size: 15px;
							height: 50px;
						}
						.el-input-number {
							width: calc(100% - 100px);
						}
						.el-input-number .el-input__inner {
							text-align: left;
							border: 0px solid #fff;
							border-radius: 0 10px 10px 0;
							padding: 0 10px;
							outline: none;
							color: #666;
							width: 100%;
							font-size: 15px;
							height: 50px;
						}
						.el-input-number .el-input-number__decrease {
							display: none;
						}
						.el-input-number .el-input-number__increase {
							display: none;
						}
						.el-select {
							width: calc(100% - 100px);
						}
						.el-select .el-input__inner {
							border: 0px solid #fff;
							border-radius: 0 10px 10px 0;
							padding: 0 10px;
							outline: none;
							color: #666;
							width: 100%;
							font-size: 15px;
							height: 50px;
						}
						.el-select .el-input__inner:focus {
							border: 0px solid #157ED2;
							border-radius: 0 10px 10px 0;
							padding: 0 10px;
							color: #000;
							width: 100%;
							font-size: 15px;
							height: 50px;
						}
						.el-date-editor {
							width: calc(100% - 100px);
						}
						.el-date-editor .el-input__inner {
							border: 0px solid #fff;
							border-radius: 0 10px 10px 0;
							padding: 0 10px 0 30px;
							outline: none;
							color: #666;
							width: 100%;
							font-size: 15px;
							height: 50px;
						}
						.el-date-editor .el-input__inner:focus {
							border: 0px solid #157ED2;
							border-radius: 0 10px 10px 0;
							padding: 0 10px 0 30px;
							color: #000;
							width: 100%;
							font-size: 15px;
							height: 50px;
						}
						.el-upload--picture-card {
							background: transparent;
							border: 0;
							border-radius: 0;
							width: auto;
							height: auto;
							line-height: initial;
							vertical-align: middle;
						}
						.upload .upload-img {
							border: 1px solid #999;
							cursor: pointer;
							border-radius: 8px;
							margin: 5px 0 0 10px;
							color: #999;
							background: #fff;
							width: 72px;
							font-size: 22px;
							line-height: 38px;
							text-align: center;
							height: 38px;
						}
						.el-upload-list .el-upload-list__item {
							border: 1px solid #999;
							cursor: pointer;
							border-radius: 8px;
							margin: 5px 0 0 10px;
							color: #999;
							background: #fff;
							width: 72px;
							font-size: 22px;
							line-height: 38px;
							text-align: center;
							height: 38px;
							font-size: 14px;
							line-height: 1.8;
						}
						.el-upload .el-icon-plus {
							border: 1px solid #999;
							cursor: pointer;
							border-radius: 8px;
							margin: 5px 0 0 10px;
							color: #999;
							background: #fff;
							width: 72px;
							font-size: 22px;
							line-height: 38px;
							text-align: center;
							height: 38px;
						}
						.el-upload__tip {
							color: #838fa1;
							display: none;
						}
						.emailInput {
							border: 0px solid #fff;
							border-radius: 0 10px 10px 0;
							padding: 0 12px;
							margin: 0;
							outline: none;
							color: #666;
							background: #fff;
							width: 100%;
							font-size: 15px;
							height: 50px;
						}
						.emailInput:focus {
							border: 0px solid #157ED2;
							border-radius: 0 10px 10px 0;
							padding: 0 12px;
							color: #000;
							width: 100%;
							font-size: 15px;
							height: 50px;
						}
						.el-btn {
							border: 0;
							cursor: pointer;
							border-radius: 4px;
							padding: 0;
							margin: 0 0 0 5px;
							outline: none;
							color: #fff;
							background: #18725d;
							width: 90px;
							font-size: 14px;
							line-height: 50px;
							height: 50px;
						}
						.el-btn:hover {
							opacity: 0.9;
						}
						
						.el-input__inner::placeholder {
							color: #999;
							font-size: 13px;
						}
						input::placeholder {
							color: #999;
							font-size: 13px;
						}
						.editor {
							border: none;
							background: #fff;
							width: calc(100% - 100px);
							height: auto;
						}
					}
				}
				.register-btn {
					margin: 0 auto;
					width: 90%;
				}
				.register-btn1 {
					width: 100%;
				}
				.register-btn2 {
					margin: 20px 0 0;
					width: 100%;
					text-align: right;
				}
				.register_btn {
					border: 0;
					cursor: pointer;
					padding: 0 10px;
					margin: 20px auto 5px;
					color: #fff;
					font-weight: bold;
					display: block;
					font-size: 22px;
					border-radius: 4px;
					outline: none;
					background: #18725d;
					width: 100%;
					height: 50px;
				}
				.register_btn:hover {
					opacity: 0.5;
				}
				.has_btn {
					cursor: pointer;
					padding: 0;
					color: #959595;
					display: inline-block;
					text-decoration: none;
					font-size: 15px;
					line-height: 1;
				}
				.has_btn:hover {
					opacity: 0.5;
				}
			}
			.idea1 {
				background: red;
				display: none;
				width: 100%;
				height: 40px;
			}
			.idea2 {
				background: blue;
				display: none;
				width: 100%;
				height: 40px;
			}
		}
	}
	
	::-webkit-scrollbar {
		display: none;
	}
</style>
