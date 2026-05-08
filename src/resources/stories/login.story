Narrative:
作为一个注册用户
我想要能够登录系统
以便访问我的账户功能

Scenario: 使用正确的凭证完成登录
Given 用户打开登录页面
When 用户输入用户名 guocuijian 并点击next
And 用户输入密码 Admin_1234,并提交
Then 用户应该进入主页
