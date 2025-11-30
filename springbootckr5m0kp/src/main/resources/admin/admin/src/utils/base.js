const base = {
    get() {
        return {
            url : "http://localhost:8080/springbootckr5m0kp/",
            name: "springbootckr5m0kp",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbootckr5m0kp/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于Hadoop的宁波旅游推荐周边商城实现与设计"
        } 
    }
}
export default base
