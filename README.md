# 三维模型智能管理平台——后端部分

欢迎来到我个人项目的后端实现！前端代码请访问：
```
https://github.com/Star4396/MyProject
```

## 注意事项

使用前需要进入到
```
target/classes/application.yml
```
修改password, url来连接到你个人的数据库

修改path修改文件上传后的存储路径（通常路径选择为本项目底下的files文件夹）

## 使用

将该项目克隆到与前端的**同级目录**下

```bash
git clone https://github.com/Star4396/springboot.git
```

打开本项目，等安装结束后，就可以在Spring Boot Dashboard中启动服务器了！

## 项目结构

```
你的路径/
├── MyProject       # 前端代码
├── springboot      # 后端代码
│   ├── files/      # 文件上传存储路径, 自行新建, 可修改为其他名称
│   ├── src/        
│   ├── target/ 
│   ├── .gitignore
│   └── README.md

```