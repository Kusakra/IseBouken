<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>

<html>
<head>
  <meta charset="UTF-8">
  <title>异世冒险</title>
  <link rel="stylesheet" href="css/element.css">
  <script src="js/popup.js"></script>
  <style>
    body {
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
      background-image: url('images/bkg_login.png');
      background-size: contain;
      background-repeat: no-repeat;
      background-position: center;
    }
    .container {
      width: 280px;
      height: 300px;
      background-color: rgba(100, 150, 220, 0.7);
      padding: 40px;
      border-radius: 10px;
      text-align: center;
      position: relative;
    }
    .title {
      font-size: 40px;
      color: #f58c36;
      background-color: #ffdf99;
      padding: 10px 30px;
      border-radius: 6px;
      display: inline-block;
    }
    .server {
      margin: 20px auto;
      width: 100px;
      background-color: #f58c36;
      color: white;
      padding: 5px 15px;
      border-radius: 4px;
    }
    .button {
      background-color: #a3c5f5;
      color: #fff;
      font-size: 22px;
      border: none;
      margin: 10px;
      padding: 10px 30px;
      border-radius: 6px;
      cursor: pointer;
    }
    .setting {
      position: absolute;
      top: 10px;
      right: 10px;
      background-color: #4a6fa3;
      color: white;
      padding: 5px 10px;
      border-radius: 4px;
      cursor: pointer;
    }
    .login-box {
      display: flex;
      flex-direction: column;
    }
    .login-box input{
      height: 30px;
      width: 200px;
      font-size: 20px;
      border: 1px solid black;
      margin-bottom: 5px;
    }
    .login-button {
      display: flex;
      justify-content: space-between;
    }
  </style>
</head>
<body>
<div id="container" class="container">
  <div class="setting">设置</div>
  <div class="title">异世冒险</div>
  <div class="server">
    <span style="color:white;">●</span> 本地主机
  </div>

  <form class="login-box" id="form" method="POST">
    <div>
      <input id="id" type="text" name="userid" value="${sessionScope.userid}" placeholder="用户名">
    </div>
    <div>
      <input id="password" type="password" name="password" value="${sessionScope.password}" placeholder="密码"><br>
    </div>
    <div id="nicknameDiv" style="display: none">
      <input id="nickname" type="text" name="username" value="${sessionScope.nickname}" placeholder="昵称">
    </div>
    <div class="login-button">
      <button type="submit" class="button" formaction="login">登录</button>
      <button type="button" class="button" onclick="register()">注册</button>
    </div>

  </form>

  <form action="index" method="get" style="display: none;">
    <button type="submit">测试函数</button>
  </form>

  <script>
    const errMsg = '${requestScope.errMsg}';
    if (errMsg.trim() !== "") {
      popup('container', errMsg);
    }

      function register(){
        const id = document.getElementById('id');
        const password = document.getElementById('password');
        const nicknameDiv = document.getElementById('nicknameDiv');
        const nicknameInput = document.getElementById('nickname');
        const form = document.getElementById('form');

        if (nicknameDiv.style.display === 'none') {
          nicknameDiv.style.display = 'block';
          nicknameInput.focus();
        }
        else {
          if (!id.value.trim()) {
            popup('container', "用户名不能为空哦");
            return;
          }
          if (!password.value.trim()) {
            popup('container', "密码不能为空哦");
            return;
          }
          if (!nicknameInput.value.trim()) {
            popup('container', "昵称不能为空哦");
            return;
          }
          form.action = 'register';
          form.submit();
        }
      }
  </script>
</div>
</body>
</html>

