const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot0m444j0e/",
            name: "springboot0m444j0e",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot0m444j0e/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于协同过滤算法的高校兼职平台"
        } 
    }
}
export default base
