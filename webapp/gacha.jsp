<%@ page import="com.kusakra.game.isebouken.model.User" %><%
    // 重定向至登录
    User user = (User)session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>异世冒险</title>
    <link rel="stylesheet" href="css/base.css">
    <link rel="stylesheet" href="css/layout.css">
    <link rel="stylesheet" href="css/theme.css">
    <link rel="stylesheet" href="css/element.css">
    <link rel="stylesheet" href="css/gacha.css">
    <script src="js/setting.js"></script>
    <script src="js/popup.js"></script>
    <script src="js/gacha.js"></script>
    <style>
        .gacha-top {
            background-size: contain;
            background-image: url(images/bkg_gacha.png);
            background-position: center;
            flex: 0 0 70%;
            display: flex;
            border: 1px solid grey;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
<div class="game-screen">
    <!-- 顶部栏 -->
    <div class="top-bar">
        <div class="top-left">
            <button onclick="window.history.back()">返回</button>
        </div>
        <div class="top-right">
            <button onclick="window.location='main.jsp'">主界面</button>
            <%--<button>设置</button>--%>
        </div>
    </div>

    <!-- 主体区域 -->
    <div id="gacha" class="gacha">
        <%-- 抽卡界面 --%>
        <div class="gacha-area">
            <div class="gacha-top">
            </div>
            <%-- 按钮 --%>
            <div class="gacha-button">
                <div></div>
                <div style="flex: 0 0 50%; display: flex; justify-content: space-between;">
                    <button class="roll" onclick="roll(209, 1)">90💎寻访一次</button>
                    <button class="roll" onclick="roll(209, 10)">900💎寻访十次</button>
                    <button onclick="test_popup()" style="display: none">Test Button</button>
                </div>

            </div>
        </div>

        <div id="pop_bkg" style="position: absolute; top:0; height: 100%; width: 100%; display: none;">
            <div id="popup">
                <img id="equipImg" alt="装备图片">
                <div>
                    <div id="equipName"></div>
                    <div id="equipDesc"></div>
                </div>
            </div>
        </div>

    </div>
</div>

<script>
    let equipQueue = [];   // 装备队列
    const popup_el = document.getElementById("popup");
    const pop_bkg = document.getElementById("pop_bkg");
    const img = document.getElementById("equipImg");
    const nameBox = document.getElementById("equipName");
    const descBox = document.getElementById("equipDesc");

    // 防止点击弹窗本体关闭
    popup.addEventListener("click", (e) => e.stopPropagation());
</script>

</body>
</html>
