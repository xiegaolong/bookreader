# BookReader

#### 介绍
BookReader,在线编辑和阅读.只需电脑安装了JDK，无需连接数据库，一键运行。
支持在线 编辑 markdown,有编辑模式和阅读模式可切换

参数介绍：
~~~ script
初始账号密码为：admin/admin123456

进入首页

修改完成之后重启：
linux 用户：
netstat -ntlp | grep 9527   #找到进程号，如果已经启动的话
kill -9 进程号   # 杀死进程
然后执行 ./startup.sh
如果没权限的话先执行：chmod 755 ./startup.sh

windows 用户：
如果是通过startup.bat启动的，关闭窗口再双击 startup.bat
如果是通过startup_background.bat 后台启动的，
执行以下动作
netstat -ano | findstr 9527 #找到进程号，如果已经启动的话
找到进程号
taskkill /pid 进程号 /F
然后双击 startup_background.bat


系统使用，解压 bookreader.zip 到某个文件夹目录，如：windows用户解压到C:\\ 或 D:\\等
linux用户解压到/目录
最终目录结构如下
D:
-  bookreader.jar
-  startup.bat  # windows启动脚本，前台启动，关闭窗口系统停止
-  startup_background.bat    #windows 后台启动脚本，不会出现窗口
-  startup.sh    #linux启动脚本
-  system.config   #配置文件,开始没有，系统启动之后自动生成
-  data    #存储知识库数据，自动创建
---  resource: 上传图片存放目录
---  test   #知识库path,在设置页面维护
------  md   #存储markdown文件的目录，自动生成
------  menu.json   #自动生成


~~~






#### 软件架构
SpringBoot + Editor.md

#### 运行效果
![输入图片说明](https://foruda.gitee.com/images/1764816612915179668/8c72b208_1152146.png "1.png")

![输入图片说明](https://foruda.gitee.com/images/1764816630766992748/ecf7620e_1152146.png "2.png")

![输入图片说明](https://foruda.gitee.com/images/1764816697503426981/fc730edc_1152146.png "3.png")

![输入图片说明](https://foruda.gitee.com/images/1764816716437366042/b2eb6225_1152146.png "4.png")

进入编辑模式可以维护菜单
![输入图片说明](5.png)

![输入图片说明](6.png)
