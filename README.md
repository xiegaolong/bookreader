# BookReader

#### 介绍
BookReader,在线编辑和阅读.只需电脑安装了JDK，无需连接数据库，直接一键运行。

参数介绍：
~~~ script
初始账号密码为：admin/123456
可以在application-dev.yml 或 application-prod.yml 中维护
init:
  title: 我的的知识库
  username: admin
  password: 123456


windows用户：
在 D盘新建 bookreader/data/md,bookreader/data/menu,bookreader/data/resource目录
将bookreader.jar 放在 D://bookreader目录，双击 startup.bat

linux用户：
在根目录新建 bookreader/data/md,bookreader/data/menu,bookreader/data/resource目录
将bookreader.jar 放在 /bookreader目录，双击 startup.sh


- md: 存储markdown文件的目录
- menu: 保存菜单menu.json 的目录
- resource: 上传图片存放目录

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